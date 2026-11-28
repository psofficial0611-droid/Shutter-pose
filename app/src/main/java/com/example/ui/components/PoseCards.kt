package com.example.ui.components

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PoseCatalog
import com.example.model.CategoryId
import com.example.model.CategoryInfo
import com.example.model.GenderFilter
import com.example.model.PoseIdea
import com.example.model.SubFilter
import java.net.URLEncoder

fun openReferenceUrl(
    context: Context,
    query: String,
    isPinterest: Boolean,
    onNoBrowser: () -> Unit
) {
    val encoded = URLEncoder.encode(query, "UTF-8")
    val url = if (isPinterest) {
        "https://www.pinterest.com/search/pins/?q=$encoded"
    } else {
        "https://www.google.com/search?tbm=isch&q=$encoded"
    }
    try {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        onNoBrowser()
    }
}

@Composable
fun CategoryGridCard(
    category: CategoryInfo,
    coverPhotoUrl: String?,
    isCoverLoading: Boolean,
    itemCount: Int,
    onRetryCover: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor = category.accentColor.copy(alpha = 0.34f)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(0.84f)
            .testTag("category_card_${category.id.routeKey}")
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        border = BorderStroke(1.dp, borderColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Full-bleed real human photograph cover
            RealHumanPhotoFrame(
                imageUrl = coverPhotoUrl,
                contentDescription = category.title,
                accentColor = category.accentColor,
                isLoadingRemoteList = isCoverLoading,
                onRetry = onRetryCover,
                modifier = Modifier.fillMaxSize()
            )

            // Editorial bottom gradient scrim for razor-sharp typography over any photo
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colorStops = arrayOf(
                                0.0f to Color(0x5511100F),
                                0.42f to Color(0x2811100F),
                                0.72f to Color(0xCC11100F),
                                1.0f to Color(0xF211100F)
                            )
                        )
                    )
            )

            // Top row: badge + count pill
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .padding(10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xB8141210),
                    border = BorderStroke(0.8.dp, category.accentColor.copy(alpha = 0.55f))
                ) {
                    Text(
                        text = category.badgeText,
                        style = MaterialTheme.typography.labelSmall,
                        color = category.accentColor,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                    )
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xB8141210)
                ) {
                    Text(
                        text = if (category.id == CategoryId.SAVED) "$itemCount" else "$itemCount",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFF4EFE8),
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                    )
                }
            }

            // Bottom editorial caption
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 12.dp, vertical = 12.dp)
            ) {
                Text(
                    text = category.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color(0xFFF7F2EB),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = category.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFD5CCC0),
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun SavedWideCategoryCard(
    category: CategoryInfo,
    savedCount: Int,
    coverPhotoUrl: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("category_card_${category.id.routeKey}")
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        border = BorderStroke(1.dp, category.accentColor.copy(alpha = 0.4f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            category.accentColor.copy(alpha = 0.18f),
                            Color.Transparent
                        )
                    )
                )
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (!coverPhotoUrl.isNullOrBlank()) {
                RealHumanPhotoFrame(
                    imageUrl = coverPhotoUrl,
                    contentDescription = category.title,
                    accentColor = category.accentColor,
                    isLoadingRemoteList = false,
                    modifier = Modifier
                        .size(54.dp)
                        .clip(RoundedCornerShape(14.dp))
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(category.accentColor.copy(alpha = 0.22f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = null,
                        tint = category.accentColor,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${category.badgeText} · $savedCount SAVED",
                    style = MaterialTheme.typography.labelSmall,
                    color = category.accentColor
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = category.title,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = category.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = null,
                tint = category.accentColor,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun PoseIdeaCard(
    pose: PoseIdea,
    photoUrl: String?,
    isPhotoLoading: Boolean,
    isSaved: Boolean,
    onCardClick: () -> Unit,
    onToggleSave: () -> Unit,
    onRetryPhoto: () -> Unit,
    modifier: Modifier = Modifier,
    showCategoryTag: Boolean = false
) {
    val categoryInfo = PoseCatalog.getCategoryInfo(pose.categoryId)
    val accent = categoryInfo.accentColor
    val heartScale by animateFloatAsState(
        targetValue = if (isSaved) 1.16f else 1.0f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "heart_scale"
    )

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("pose_card_${pose.id}")
            .clip(MaterialTheme.shapes.large)
            .clickable(onClick = onCardClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Real human photograph preview
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.92f)
                    .clip(RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp))
            ) {
                RealHumanPhotoFrame(
                    imageUrl = photoUrl,
                    contentDescription = pose.title,
                    accentColor = accent,
                    isLoadingRemoteList = isPhotoLoading,
                    onRetry = onRetryPhoto,
                    modifier = Modifier.fillMaxSize()
                )

                // Top-left contextual tag (Gender, SubFilter, or Category)
                val pillLabel = when {
                    showCategoryTag -> categoryInfo.title
                    pose.gender != GenderFilter.ALL -> pose.gender.label
                    pose.subFilter != SubFilter.ALL -> pose.subFilter.label
                    else -> null
                }

                if (pillLabel != null) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color(0xB8141210),
                        border = BorderStroke(0.8.dp, accent.copy(alpha = 0.55f)),
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(8.dp)
                    ) {
                        Text(
                            text = pillLabel.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = accent,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                }

                // Heart button with 48dp accessible touch target
                IconButton(
                    onClick = onToggleSave,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .minimumInteractiveComponentSize()
                        .testTag("save_button_${pose.id}")
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(CircleShape)
                            .background(Color(0xB8141210)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (isSaved) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = stringResource(
                                if (isSaved) R.string.cd_unsave else R.string.cd_save
                            ),
                            tint = if (isSaved) Color(0xFFE36B78) else Color(0xFFF4EFE8),
                            modifier = Modifier
                                .size(19.dp)
                                .scale(heartScale)
                        )
                    }
                }
            }

            // Pose metadata body
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 12.dp)
            ) {
                Text(
                    text = pose.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 2,
                    minLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CameraAlt,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = pose.framing,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
