package com.example.model

import androidx.compose.ui.graphics.Color

enum class CategoryId(val routeKey: String) {
    COUPLE_POSES("couple_poses"),
    BRIDE_GROOM("bride_groom"),
    MODEL_POSES("model_poses"),
    MATERNITY("maternity"),
    WEDDING_CINE("wedding_cine"),
    REELS_CINE("reels_cine"),
    ANGLES_SHOTS("angles_shots"),
    LIGHTING("lighting"),
    SAVED("saved");

    companion object {
        fun fromRouteKey(key: String?): CategoryId {
            return entries.firstOrNull { it.routeKey == key } ?: COUPLE_POSES
        }
    }
}

enum class GenderFilter(val label: String) {
    ALL("All"),
    GIRLS("Girls"),
    BOYS("Boys")
}

enum class SubFilter(val label: String) {
    ALL("All"),
    SOLO("Solo"),
    PARTNER("Partner"),
    ANGLES("Angles"),
    SHOT_SIZES("Shot Sizes"),
    MOVEMENTS("Movements")
}

enum class DiagramType {
    // Couple Poses
    COUPLE_FOREHEAD_TOUCH,
    COUPLE_WALK_LOOK_BACK,
    COUPLE_PIGGYBACK,
    COUPLE_HUG_BEHIND,
    COUPLE_SEATED_CHEEK,
    COUPLE_TWIRL_SPIN,
    COUPLE_SILHOUETTE_HANDS,
    COUPLE_WALL_LEAN,

    // Bride & Groom
    WEDDING_FIRST_LOOK,
    WEDDING_VEIL_REVEAL,
    WEDDING_BOUQUET_PORTRAIT,
    WEDDING_MANDAP_WIDE,
    WEDDING_ROYAL_DIP,
    WEDDING_AISLE_WALK,
    WEDDING_DUPATTA_ADJUST,
    WEDDING_RING_HANDS,

    // Model Poses (Girls & Boys)
    MODEL_GIRL_OVER_SHOULDER,
    MODEL_GIRL_STAIR_SEAT,
    MODEL_GIRL_HAIR_TOSS,
    MODEL_GIRL_WALL_CURVE,
    MODEL_GIRL_POWER_STRIDE,
    MODEL_BOY_POCKET_LEAN,
    MODEL_BOY_JACKET_SHOULDER,
    MODEL_BOY_SEATED_ELBOW,
    MODEL_BOY_WATCH_ADJUST,
    MODEL_BOY_WALK_MOTION,

    // Maternity
    MATERNITY_SOLO_WINDOW,
    MATERNITY_SOLO_GOWN_TOSS,
    MATERNITY_SOLO_HEART_BUMP,
    MATERNITY_PARTNER_BEHIND,
    MATERNITY_PARTNER_KISS_BUMP,
    MATERNITY_PARTNER_SEATED,

    // Wedding Cine
    CINE_VEIL_FLOAT,
    CINE_ORBIT_360,
    CINE_DRONE_PULLBACK,
    CINE_FOREGROUND_PUSH,
    CINE_WHIP_REACTION,
    CINE_DANCE_LOW_TRACK,
    CINE_SUN_FLARE_SLIDER,

    // Reels Cine
    REEL_SPIN_TRANSITION,
    REEL_HAIR_SPEED_RAMP,
    REEL_FOREGROUND_WIPE,
    REEL_MIRROR_HOOK,
    REEL_SHOE_TAP_FIT,
    REEL_LOW_WALK_UP,
    REEL_JACKET_RAMP,
    REEL_CAR_DOOR_WHIP,

    // Angles & Shots
    ANGLE_EYE_LEVEL,
    ANGLE_LOW,
    ANGLE_HIGH,
    ANGLE_BIRDS_EYE,
    SHOT_EXTREME_CLOSEUP,
    SHOT_MEDIUM,
    SHOT_WIDE,
    MOVE_DOLLY_PUSH,
    MOVE_GIMBAL_ORBIT,

    // Lighting
    LIGHT_GOLDEN_HOUR,
    LIGHT_WINDOW_SIDE,
    LIGHT_OPEN_SHADE,
    LIGHT_BLUE_HOUR,
    LIGHT_RIM_EDGE,
    LIGHT_SOFTBOX_45,
    LIGHT_COLOURED_GELS
}

data class CategoryInfo(
    val id: CategoryId,
    val title: String,
    val subtitle: String,
    val accentColor: Color,
    val badgeText: String,
    val supportsGenderFilter: Boolean = false,
    val subFilters: List<SubFilter> = emptyList()
)

data class PoseIdea(
    val id: String,
    val categoryId: CategoryId,
    val title: String,
    val subtitle: String,
    val framing: String,
    val cameraAngle: String,
    val cameraHeight: String,
    val posingDirection: String,
    val proTip: String,
    val diagramType: DiagramType,
    val gender: GenderFilter = GenderFilter.ALL,
    val subFilter: SubFilter = SubFilter.ALL,
    val tags: List<String> = emptyList(),
    val referenceQuery: String
)
