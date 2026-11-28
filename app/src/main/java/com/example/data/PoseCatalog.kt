package com.example.data

import com.example.model.CategoryId
import com.example.model.CategoryInfo
import com.example.model.PoseIdea

object PoseCatalog {

    val categories: List<CategoryInfo> = PoseCatalogPart1.categories

    val allPoses: List<PoseIdea> = buildList {
        addAll(PoseCatalogPart1.couplePoses)
        addAll(PoseCatalogPart1.brideGroomPoses)
        addAll(PoseCatalogPart1.modelPoses)
        addAll(PoseCatalogPart1.maternityPoses)
        addAll(PoseCatalogPart2.weddingCine)
        addAll(PoseCatalogPart2.reelsCine)
        addAll(PoseCatalogPart2.anglesAndShots)
        addAll(PoseCatalogPart2.lightingSetups)
    }

    val quickSearchSuggestions: List<String> = listOf(
        "Golden Hour",
        "Veil",
        "Girls",
        "Boys",
        "Low Angle",
        "Drone",
        "Slow-Mo",
        "Window Light",
        "Softbox",
        "Mandap"
    )

    fun getCategoryInfo(categoryId: CategoryId): CategoryInfo {
        return categories.first { it.id == categoryId }
    }

    fun getPosesForCategory(categoryId: CategoryId): List<PoseIdea> {
        return allPoses.filter { it.categoryId == categoryId }
    }

    fun getPoseById(poseId: String): PoseIdea? {
        return allPoses.firstOrNull { it.id == poseId }
    }

    fun countForCategory(categoryId: CategoryId, savedIds: Set<String>): Int {
        return if (categoryId == CategoryId.SAVED) {
            savedIds.size
        } else {
            allPoses.count { it.categoryId == categoryId }
        }
    }
}
