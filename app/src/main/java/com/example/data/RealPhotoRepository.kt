package com.example.data

import com.example.model.CategoryId
import com.example.model.GenderFilter
import com.example.model.PoseIdea
import com.example.model.SubFilter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.net.URLEncoder
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit

data class RealPhotoItem(
    val imageUrl: String,
    val fullUrl: String,
    val credit: String,
    val source: String
)

object RealPhotoRepository {

    const val USER_AGENT = "ShutterPose/1.0 (Android Photography Reference App)"

    val sharedHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(12, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .followRedirects(true)
            .addInterceptor { chain ->
                val req = chain.request().newBuilder()
                    .header("User-Agent", USER_AGENT)
                    .header("Accept", "application/json, image/*")
                    .build()
                chain.proceed(req)
            }
            .build()
    }

    private val bucketCache = ConcurrentHashMap<String, List<RealPhotoItem>>()
    private val poseGalleryCache = ConcurrentHashMap<String, List<RealPhotoItem>>()

    fun bucketKeyFor(pose: PoseIdea): String = when {
        pose.categoryId == CategoryId.MODEL_POSES && pose.gender == GenderFilter.GIRLS -> "model_girls"
        pose.categoryId == CategoryId.MODEL_POSES && pose.gender == GenderFilter.BOYS -> "model_boys"
        pose.categoryId == CategoryId.REELS_CINE && pose.gender == GenderFilter.GIRLS -> "reels_girls"
        pose.categoryId == CategoryId.REELS_CINE && pose.gender == GenderFilter.BOYS -> "reels_boys"
        pose.categoryId == CategoryId.MATERNITY && pose.subFilter == SubFilter.PARTNER -> "maternity_partner"
        pose.categoryId == CategoryId.MATERNITY -> "maternity_solo"
        else -> pose.categoryId.routeKey
    }

    fun categoryCoverBucketKey(categoryId: CategoryId): String = when (categoryId) {
        CategoryId.MODEL_POSES -> "model_girls"
        CategoryId.REELS_CINE -> "reels_girls"
        CategoryId.MATERNITY -> "maternity_solo"
        else -> categoryId.routeKey
    }

    private fun queryForBucket(bucketKey: String): Pair<String, String> = when (bucketKey) {
        "couple_poses" -> "romantic couple portrait smiling" to "romantic couple portrait"
        "bride_groom" -> "bride groom wedding portrait" to "wedding bride groom"
        "model_girls" -> "woman fashion model portrait" to "female fashion portrait"
        "model_boys" -> "man fashion model portrait" to "male fashion portrait"
        "maternity_solo" -> "pregnant woman maternity portrait" to "pregnant woman portrait"
        "maternity_partner" -> "pregnant couple maternity portrait" to "maternity couple"
        "wedding_cine" -> "wedding couple dancing celebration" to "wedding dance couple"
        "reels_girls" -> "stylish woman street fashion portrait" to "woman street style portrait"
        "reels_boys" -> "stylish man street fashion portrait" to "man street style portrait"
        "angles_shots" -> "person portrait outdoor photography" to "portrait photography person"
        "lighting" -> "golden hour sunset portrait woman" to "sunlight portrait person"
        else -> "portrait photography person" to "portrait person"
    }

    suspend fun fetchBucketPhotos(bucketKey: String, forceRefresh: Boolean = false): List<RealPhotoItem> {
        if (!forceRefresh) {
            bucketCache[bucketKey]?.takeIf { it.isNotEmpty() }?.let { return it }
        }
        val (primaryQuery, fallbackQuery) = queryForBucket(bucketKey)
        val photos = searchRealHumanPhotos(primaryQuery, fallbackQuery, limit = 18)
        if (photos.isNotEmpty()) {
            bucketCache[bucketKey] = photos
        }
        return photos
    }

    suspend fun fetchPoseGallery(pose: PoseIdea, forceRefresh: Boolean = false): List<RealPhotoItem> {
        if (!forceRefresh) {
            poseGalleryCache[pose.id]?.takeIf { it.isNotEmpty() }?.let { return it }
        }
        // Build focused human-photo query from the pose's reference query
        val shortQuery = pose.referenceQuery
            .replace("photography", "", ignoreCase = true)
            .replace("example", "", ignoreCase = true)
            .replace("tutorial", "", ignoreCase = true)
            .replace("diagram", "", ignoreCase = true)
            .trim()
            .split(Regex("\\s+"))
            .take(5)
            .joinToString(" ")

        val (_, bucketFallback) = queryForBucket(bucketKeyFor(pose))
        val photos = searchRealHumanPhotos(shortQuery, bucketFallback, limit = 8)
        if (photos.isNotEmpty()) {
            poseGalleryCache[pose.id] = photos
        }
        return photos
    }

    private suspend fun searchRealHumanPhotos(
        primaryQuery: String,
        fallbackQuery: String,
        limit: Int
    ): List<RealPhotoItem> = withContext(Dispatchers.IO) {
        // 1. Try Openverse (Flickr, StockSnap, WordPress Photo Directory, Rawpixel real JPEG photos)
        val openversePrimary = queryOpenverse(primaryQuery, limit)
        if (openversePrimary.size >= 4) return@withContext openversePrimary

        // 2. Try Wikimedia Commons real JPEG photographs
        val wikiPrimary = queryWikimediaCommons(primaryQuery, limit)
        val combinedPrimary = (openversePrimary + wikiPrimary).distinctBy { it.imageUrl }
        if (combinedPrimary.size >= 3) return@withContext combinedPrimary

        // 3. Fallback broader human-portrait query on Openverse then Wikimedia
        val openverseFallback = queryOpenverse(fallbackQuery, limit)
        val wikiFallback = if (openverseFallback.size < 4) queryWikimediaCommons(fallbackQuery, limit) else emptyList()
        (combinedPrimary + openverseFallback + wikiFallback).distinctBy { it.imageUrl }
    }

    private fun queryOpenverse(query: String, limit: Int): List<RealPhotoItem> {
        return try {
            val encoded = URLEncoder.encode(query, "UTF-8")
            val url = "https://api.openverse.org/v1/images/?q=$encoded&category=photograph&extension=jpg&page_size=$limit&mature=false"
            val request = Request.Builder().url(url).get().build()
            sharedHttpClient.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return emptyList()
                val body = response.body?.string() ?: return emptyList()
                val root = JSONObject(body)
                val results = root.optJSONArray("results") ?: return emptyList()
                buildList {
                    for (i in 0 until results.length()) {
                        val obj = results.optJSONObject(i) ?: continue
                        val thumb = obj.optString("thumbnail").takeIf { it.startsWith("https://") }
                        val raw = obj.optString("url").takeIf { it.startsWith("https://") }
                        val bestUrl = thumb ?: raw ?: continue
                        val width = obj.optInt("width", 800)
                        val height = obj.optInt("height", 800)
                        if (width in 1..250 || height in 1..250) continue
                        val title = obj.optString("title").lowercase()
                        if (title.contains("diagram") || title.contains("vector") || title.contains("icon") || title.contains("logo")) {
                            continue
                        }
                        val creator = obj.optString("creator").ifBlank { "Openverse Photographer" }
                        val source = obj.optString("source").replaceFirstChar { it.uppercase() }.ifBlank { "Web" }
                        add(
                            RealPhotoItem(
                                imageUrl = bestUrl,
                                fullUrl = raw ?: bestUrl,
                                credit = creator,
                                source = source
                            )
                        )
                    }
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun queryWikimediaCommons(query: String, limit: Int): List<RealPhotoItem> {
        return try {
            val encoded = URLEncoder.encode("$query filetype:bitmap", "UTF-8")
            val url = "https://commons.wikimedia.org/w/api.php?action=query&generator=search&gsrnamespace=6&gsrsearch=$encoded&gsrlimit=$limit&prop=imageinfo&iiprop=url|mime|size&iiurlwidth=800&format=json"
            val request = Request.Builder().url(url).get().build()
            sharedHttpClient.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return emptyList()
                val body = response.body?.string() ?: return emptyList()
                val root = JSONObject(body)
                val pages = root.optJSONObject("query")?.optJSONObject("pages") ?: return emptyList()
                val keys = pages.keys()
                buildList {
                    while (keys.hasNext()) {
                        val key = keys.next()
                        val page = pages.optJSONObject(key) ?: continue
                        val title = page.optString("title").lowercase()
                        if (title.contains("diagram") || title.contains("logo") || title.contains("icon") || title.contains("map")) {
                            continue
                        }
                        val infoArr = page.optJSONArray("imageinfo") ?: continue
                        val info = infoArr.optJSONObject(0) ?: continue
                        val mime = info.optString("mime").lowercase()
                        if (mime != "image/jpeg") continue
                        val width = info.optInt("width", 0)
                        val height = info.optInt("height", 0)
                        if (width < 400 || height < 300) continue
                        val thumbUrl = info.optString("thumburl").takeIf { it.startsWith("https://") }
                        val fullUrl = info.optString("url").takeIf { it.startsWith("https://") }
                        val best = thumbUrl ?: fullUrl ?: continue
                        add(
                            RealPhotoItem(
                                imageUrl = best,
                                fullUrl = fullUrl ?: best,
                                credit = "Wikimedia Commons",
                                source = "Commons"
                            )
                        )
                    }
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }
}
