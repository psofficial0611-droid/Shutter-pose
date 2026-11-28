package com.example.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PoseCatalog
import com.example.data.RealPhotoRepository
import com.example.model.CategoryId
import com.example.model.GenderFilter
import com.example.model.PoseIdea
import com.example.model.SubFilter
import com.example.ui.components.PoseIdeaCard
import com.example.viewmodel.ShutterPoseUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryScreen(
    categoryId: CategoryId,
    uiState: ShutterPoseUiState,
    poses: List<PoseIdea>,
    selectedGender: GenderFilter,
    selectedSubFilter: SubFilter,
    columns: Int,
    onEnsureLoaded: () -> Unit,
    onRetryBucket: (String) -> Unit,
    onBack: () -> Unit,
    onGenderSelected: (GenderFilter) -> Unit,
    onSubFilterSelected: (SubFilter) -> Unit,
    onPoseClick: (String) -> Unit,
    onToggleSave: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val categoryInfo = PoseCatalog.getCategoryInfo(categoryId)

    LaunchedEffect(categoryId) {
        onEnsureLoaded()
    }

    Column(modifier = modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                Column {
                    Text(
                        text = categoryInfo.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "${poses.size} ready-to-shoot ideas",
                        style = MaterialTheme.typography.labelSmall,
                        color = categoryInfo.accentColor
                    )
                }
            },
            navigationIcon = {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("category_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = stringResource(R.string.cd_back)
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.background
            )
        )

        if (categoryInfo.supportsGenderFilter) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.testTag("gender_filter_row")
            ) {
                items(GenderFilter.entries) { gender ->
                    val selected = selectedGender == gender
                    FilterChip(
                        selected = selected,
                        onClick = { onGenderSelected(gender) },
                        label = { Text(gender.label) },
                        leadingIcon = if (selected) {
                            {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        } else null,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = categoryInfo.accentColor.copy(alpha = 0.22f),
                            selectedLabelColor = categoryInfo.accentColor,
                            selectedLeadingIconColor = categoryInfo.accentColor
                        ),
                        modifier = Modifier.testTag("gender_chip_${gender.name.lowercase()}")
                    )
                }
            }
        }

        if (categoryInfo.subFilters.isNotEmpty()) {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.testTag("sub_filter_row")
            ) {
                items(categoryInfo.subFilters) { sub ->
                    val selected = selectedSubFilter == sub
                    FilterChip(
                        selected = selected,
                        onClick = { onSubFilterSelected(sub) },
                        label = { Text(sub.label) },
                        leadingIcon = if (selected) {
                            {
                                Icon(
                                    imageVector = Icons.Rounded.Check,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        } else null,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = categoryInfo.accentColor.copy(alpha = 0.22f),
                            selectedLabelColor = categoryInfo.accentColor,
                            selectedLeadingIconColor = categoryInfo.accentColor
                        ),
                        modifier = Modifier.testTag("subfilter_chip_${sub.name.lowercase()}")
                    )
                }
            }
        }

        Surface(
            color = categoryInfo.accentColor.copy(alpha = 0.1f),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp),
            shape = MaterialTheme.shapes.medium
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = categoryInfo.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        Spacer(modifier = Modifier.height(4.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(columns),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 6.dp, bottom = 24.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier
                .fillMaxSize()
                .testTag("category_pose_grid")
        ) {
            items(poses, key = { it.id }) { pose ->
                val bucketKey = RealPhotoRepository.bucketKeyFor(pose)
                PoseIdeaCard(
                    pose = pose,
                    photoUrl = uiState.primaryPhotoForPose(pose)?.imageUrl,
                    isPhotoLoading = uiState.isBucketLoading(bucketKey),
                    isSaved = pose.id in uiState.savedIds,
                    onCardClick = { onPoseClick(pose.id) },
                    onToggleSave = { onToggleSave(pose.id) },
                    onRetryPhoto = { onRetryBucket(bucketKey) }
                )
            }
        }
    }
}
