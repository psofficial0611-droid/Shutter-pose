package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.FavoritesRepository
import com.example.data.PoseCatalog
import com.example.data.RealPhotoItem
import com.example.data.RealPhotoRepository
import com.example.model.CategoryId
import com.example.model.GenderFilter
import com.example.model.PoseIdea
import com.example.model.SubFilter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class ShutterPoseUiState(
    val savedIds: Set<String> = emptySet(),
    val isDarkTheme: Boolean = true,
    val searchQuery: String = "",
    val selectedGenderByCategory: Map<CategoryId, GenderFilter> = emptyMap(),
    val selectedSubFilterByCategory: Map<CategoryId, SubFilter> = emptyMap(),
    val showViewfinderGrid: Boolean = false,
    val bucketPhotos: Map<String, List<RealPhotoItem>> = emptyMap(),
    val loadingBuckets: Set<String> = emptySet(),
    val poseGalleries: Map<String, List<RealPhotoItem>> = emptyMap(),
    val loadingPoseIds: Set<String> = emptySet()
) {
    val savedPoses: List<PoseIdea>
        get() = PoseCatalog.allPoses.filter { it.id in savedIds }

    val searchResults: List<PoseIdea>
        get() {
            val q = searchQuery.trim().lowercase()
            if (q.isEmpty()) return PoseCatalog.allPoses
            return PoseCatalog.allPoses.filter { pose ->
                val catTitle = PoseCatalog.getCategoryInfo(pose.categoryId).title.lowercase()
                pose.title.lowercase().contains(q) ||
                    pose.subtitle.lowercase().contains(q) ||
                    pose.framing.lowercase().contains(q) ||
                    pose.cameraAngle.lowercase().contains(q) ||
                    pose.cameraHeight.lowercase().contains(q) ||
                    pose.posingDirection.lowercase().contains(q) ||
                    pose.proTip.lowercase().contains(q) ||
                    catTitle.contains(q) ||
                    pose.gender.label.lowercase().contains(q) ||
                    pose.subFilter.label.lowercase().contains(q) ||
                    pose.tags.any { it.lowercase().contains(q) }
            }
        }

    fun filteredPosesFor(categoryId: CategoryId): List<PoseIdea> {
        if (categoryId == CategoryId.SAVED) return savedPoses
        val base = PoseCatalog.getPosesForCategory(categoryId)
        val gender = selectedGenderByCategory[categoryId] ?: GenderFilter.ALL
        val sub = selectedSubFilterByCategory[categoryId] ?: SubFilter.ALL
        return base.filter { pose ->
            val genderMatches = gender == GenderFilter.ALL || pose.gender == gender || pose.gender == GenderFilter.ALL
            val subMatches = sub == SubFilter.ALL || pose.subFilter == sub || pose.subFilter == SubFilter.ALL
            genderMatches && subMatches
        }
    }

    fun coverPhotoForCategory(categoryId: CategoryId): RealPhotoItem? {
        if (categoryId == CategoryId.SAVED) {
            val firstSaved = savedPoses.firstOrNull() ?: return null
            return primaryPhotoForPose(firstSaved)
        }
        val key = RealPhotoRepository.categoryCoverBucketKey(categoryId)
        return bucketPhotos[key]?.firstOrNull()
    }

    fun primaryPhotoForPose(pose: PoseIdea): RealPhotoItem? {
        // Prefer pose-specific gallery first if already fetched
        poseGalleries[pose.id]?.firstOrNull()?.let { return it }
        val key = RealPhotoRepository.bucketKeyFor(pose)
        val pool = bucketPhotos[key].orEmpty()
        if (pool.isEmpty()) return null
        val peers = PoseCatalog.allPoses.filter { RealPhotoRepository.bucketKeyFor(it) == key }
        val idx = peers.indexOfFirst { it.id == pose.id }.coerceAtLeast(0)
        return pool[idx % pool.size]
    }

    fun galleryForPose(pose: PoseIdea): List<RealPhotoItem> {
        val specific = poseGalleries[pose.id].orEmpty()
        val fallback = primaryPhotoForPose(pose)
        return if (specific.isNotEmpty()) {
            specific
        } else if (fallback != null) {
            listOf(fallback)
        } else {
            emptyList()
        }
    }

    fun isBucketLoading(bucketKey: String): Boolean = bucketKey in loadingBuckets
}

class ShutterPoseViewModel(application: Application) : AndroidViewModel(application) {

    private val favoritesRepository = FavoritesRepository(application.applicationContext)

    private val searchQueryFlow = MutableStateFlow("")
    private val genderFiltersFlow = MutableStateFlow<Map<CategoryId, GenderFilter>>(emptyMap())
    private val subFiltersFlow = MutableStateFlow<Map<CategoryId, SubFilter>>(emptyMap())
    private val viewfinderGridFlow = MutableStateFlow(false)
    private val bucketPhotosFlow = MutableStateFlow<Map<String, List<RealPhotoItem>>>(emptyMap())
    private val loadingBucketsFlow = MutableStateFlow<Set<String>>(emptySet())
    private val poseGalleriesFlow = MutableStateFlow<Map<String, List<RealPhotoItem>>>(emptyMap())
    private val loadingPoseIdsFlow = MutableStateFlow<Set<String>>(emptySet())

    private val corePrefsFlow = combine(
        favoritesRepository.savedPoseIds,
        favoritesRepository.isDarkTheme,
        searchQueryFlow,
        genderFiltersFlow,
        subFiltersFlow
    ) { saved, dark, query, genders, subs ->
        CoreUiSlice(saved, dark, query, genders, subs)
    }

    private val photoSliceFlow = combine(
        viewfinderGridFlow,
        bucketPhotosFlow,
        loadingBucketsFlow,
        poseGalleriesFlow,
        loadingPoseIdsFlow
    ) { grid, buckets, loadingBuckets, galleries, loadingPoses ->
        PhotoUiSlice(grid, buckets, loadingBuckets, galleries, loadingPoses)
    }

    val uiState: StateFlow<ShutterPoseUiState> = combine(
        corePrefsFlow,
        photoSliceFlow
    ) { core, photos ->
        ShutterPoseUiState(
            savedIds = core.savedIds,
            isDarkTheme = core.isDarkTheme,
            searchQuery = core.searchQuery,
            selectedGenderByCategory = core.genders,
            selectedSubFilterByCategory = core.subs,
            showViewfinderGrid = photos.showGrid,
            bucketPhotos = photos.bucketPhotos,
            loadingBuckets = photos.loadingBuckets,
            poseGalleries = photos.poseGalleries,
            loadingPoseIds = photos.loadingPoseIds
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ShutterPoseUiState()
    )

    init {
        prefetchHomeCategoryCovers()
    }

    private fun prefetchHomeCategoryCovers() {
        val coverBuckets = listOf(
            "couple_poses",
            "bride_groom",
            "model_girls",
            "maternity_solo",
            "wedding_cine",
            "reels_girls",
            "angles_shots",
            "lighting"
        )
        coverBuckets.forEach { ensureBucketLoaded(it) }
    }

    fun ensureCategoryPhotosLoaded(categoryId: CategoryId, forceRefresh: Boolean = false) {
        when (categoryId) {
            CategoryId.MODEL_POSES -> {
                ensureBucketLoaded("model_girls", forceRefresh)
                ensureBucketLoaded("model_boys", forceRefresh)
            }
            CategoryId.REELS_CINE -> {
                ensureBucketLoaded("reels_girls", forceRefresh)
                ensureBucketLoaded("reels_boys", forceRefresh)
            }
            CategoryId.MATERNITY -> {
                ensureBucketLoaded("maternity_solo", forceRefresh)
                ensureBucketLoaded("maternity_partner", forceRefresh)
            }
            CategoryId.SAVED -> {
                uiState.value.savedPoses.map { RealPhotoRepository.bucketKeyFor(it) }
                    .distinct()
                    .forEach { ensureBucketLoaded(it, forceRefresh) }
            }
            else -> ensureBucketLoaded(categoryId.routeKey, forceRefresh)
        }
    }

    fun ensureAllSearchBucketsLoaded() {
        listOf(
            "couple_poses", "bride_groom", "model_girls", "model_boys",
            "maternity_solo", "maternity_partner", "wedding_cine",
            "reels_girls", "reels_boys", "angles_shots", "lighting"
        ).forEach { ensureBucketLoaded(it) }
    }

    fun ensureBucketLoaded(bucketKey: String, forceRefresh: Boolean = false) {
        if (!forceRefresh && bucketPhotosFlow.value[bucketKey]?.isNotEmpty() == true) return
        if (bucketKey in loadingBucketsFlow.value) return
        loadingBucketsFlow.value = loadingBucketsFlow.value + bucketKey
        viewModelScope.launch {
            try {
                val items = RealPhotoRepository.fetchBucketPhotos(bucketKey, forceRefresh)
                if (items.isNotEmpty()) {
                    bucketPhotosFlow.value = bucketPhotosFlow.value + (bucketKey to items)
                }
            } finally {
                loadingBucketsFlow.value = loadingBucketsFlow.value - bucketKey
            }
        }
    }

    fun ensurePoseGalleryLoaded(pose: PoseIdea, forceRefresh: Boolean = false) {
        ensureBucketLoaded(RealPhotoRepository.bucketKeyFor(pose))
        if (!forceRefresh && poseGalleriesFlow.value[pose.id]?.isNotEmpty() == true) return
        if (pose.id in loadingPoseIdsFlow.value) return
        loadingPoseIdsFlow.value = loadingPoseIdsFlow.value + pose.id
        viewModelScope.launch {
            try {
                val items = RealPhotoRepository.fetchPoseGallery(pose, forceRefresh)
                if (items.isNotEmpty()) {
                    poseGalleriesFlow.value = poseGalleriesFlow.value + (pose.id to items)
                }
            } finally {
                loadingPoseIdsFlow.value = loadingPoseIdsFlow.value - pose.id
            }
        }
    }

    fun toggleFavorite(poseId: String, onResult: ((Boolean) -> Unit)? = null) {
        viewModelScope.launch {
            val added = favoritesRepository.toggleFavorite(poseId)
            onResult?.invoke(added)
        }
    }

    fun toggleTheme() {
        val next = !uiState.value.isDarkTheme
        viewModelScope.launch {
            favoritesRepository.setDarkTheme(next)
        }
    }

    fun updateSearchQuery(query: String) {
        searchQueryFlow.value = query
    }

    fun setGenderFilter(categoryId: CategoryId, filter: GenderFilter) {
        genderFiltersFlow.value = genderFiltersFlow.value + (categoryId to filter)
    }

    fun setSubFilter(categoryId: CategoryId, filter: SubFilter) {
        subFiltersFlow.value = subFiltersFlow.value + (categoryId to filter)
    }

    fun toggleViewfinderGrid() {
        viewfinderGridFlow.value = !viewfinderGridFlow.value
    }

    fun getAdjacentPoseIds(currentPoseId: String): Pair<String?, String?> {
        val current = PoseCatalog.getPoseById(currentPoseId) ?: return null to null
        val list = uiState.value.filteredPosesFor(current.categoryId)
        val idx = list.indexOfFirst { it.id == currentPoseId }
        if (idx == -1) return null to null
        val prev = list.getOrNull(idx - 1)?.id
        val next = list.getOrNull(idx + 1)?.id
        return prev to next
    }
}

private data class CoreUiSlice(
    val savedIds: Set<String>,
    val isDarkTheme: Boolean,
    val searchQuery: String,
    val genders: Map<CategoryId, GenderFilter>,
    val subs: Map<CategoryId, SubFilter>
)

private data class PhotoUiSlice(
    val showGrid: Boolean,
    val bucketPhotos: Map<String, List<RealPhotoItem>>,
    val loadingBuckets: Set<String>,
    val poseGalleries: Map<String, List<RealPhotoItem>>,
    val loadingPoseIds: Set<String>
)
