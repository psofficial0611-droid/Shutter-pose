package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Camera
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PoseCatalog
import com.example.data.RealPhotoRepository
import com.example.model.CategoryId
import com.example.ui.components.CategoryGridCard
import com.example.ui.components.SavedWideCategoryCard
import com.example.viewmodel.ShutterPoseUiState

@Composable
fun HomeScreen(
    uiState: ShutterPoseUiState,
    columns: Int,
    onCategoryClick: (CategoryId) -> Unit,
    onRetryCategoryCover: (CategoryId) -> Unit,
    onSearchClick: () -> Unit,
    onToggleTheme: () -> Unit,
    modifier: Modifier = Modifier
) {
    val allCategories = PoseCatalog.categories
    val regularCategories = allCategories.filter { it.id != CategoryId.SAVED }
    val savedCategory = allCategories.first { it.id == CategoryId.SAVED }

    LazyVerticalGrid(
        columns = GridCells.Fixed(columns),
        modifier = modifier
            .fillMaxSize()
            .testTag("home_category_grid"),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Editorial Studio Hero Banner
        item(span = { GridItemSpan(columns) }) {
            StudioHeroHeader(
                totalIdeas = PoseCatalog.allPoses.size,
                isDarkTheme = uiState.isDarkTheme,
                onToggleTheme = onToggleTheme,
                onSearchClick = onSearchClick
            )
        }

        // Section Label
        item(span = { GridItemSpan(columns) }) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 6.dp, bottom = 2.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Shoot Guides",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "9 CATEGORIES",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        // 8 Photography & Cinematography Categories with real human photo covers
        items(regularCategories, key = { it.id.routeKey }) { category ->
            val coverBucket = RealPhotoRepository.categoryCoverBucketKey(category.id)
            CategoryGridCard(
                category = category,
                coverPhotoUrl = uiState.coverPhotoForCategory(category.id)?.imageUrl,
                isCoverLoading = uiState.isBucketLoading(coverBucket),
                itemCount = PoseCatalog.countForCategory(category.id, uiState.savedIds),
                onRetryCover = { onRetryCategoryCover(category.id) },
                onClick = { onCategoryClick(category.id) }
            )
        }

        // 9th Category: Saved Frames
        val savedCover = uiState.coverPhotoForCategory(CategoryId.SAVED)?.imageUrl
        if (columns == 2) {
            item(span = { GridItemSpan(2) }, key = savedCategory.id.routeKey) {
                SavedWideCategoryCard(
                    category = savedCategory,
                    savedCount = uiState.savedIds.size,
                    coverPhotoUrl = savedCover,
                    onClick = { onCategoryClick(CategoryId.SAVED) }
                )
            }
        } else {
            item(key = savedCategory.id.routeKey) {
                CategoryGridCard(
                    category = savedCategory,
                    coverPhotoUrl = savedCover,
                    isCoverLoading = false,
                    itemCount = uiState.savedIds.size,
                    onRetryCover = {},
                    onClick = { onCategoryClick(CategoryId.SAVED) }
                )
            }
        }
    }
}

@Composable
private fun StudioHeroHeader(
    totalIdeas: Int,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onSearchClick: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
                .clip(MaterialTheme.shapes.extraLarge)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_studio),
                contentDescription = stringResource(R.string.app_name),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(0x5511100F),
                                Color(0xAA11100F),
                                Color(0xE811100F)
                            )
                        )
                    )
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Color(0x991A1816),
                    border = BorderStroke(1.dp, Color(0x55E9A84C))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Camera,
                            contentDescription = null,
                            tint = Color(0xFFE9A84C),
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = "REAL PHOTO GUIDE · $totalIdeas IDEAS",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFFF4EFE8)
                        )
                    }
                }

                IconButton(
                    onClick = onToggleTheme,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("theme_toggle_button")
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(Color(0x991A1816)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                            contentDescription = stringResource(R.string.cd_toggle_theme),
                            tint = Color(0xFFE9A84C),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 20.dp, vertical = 18.dp)
            ) {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.displayLarge,
                    color = Color(0xFFF7F2EB)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.tagline),
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFFDCD3C8)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("home_search_bar")
                .clip(RoundedCornerShape(16.dp))
                .clickable(onClick = onSearchClick),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainer,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.Search,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = stringResource(R.string.search_placeholder),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
