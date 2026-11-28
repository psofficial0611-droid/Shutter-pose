package com.example.data

import com.example.model.CategoryId
import com.example.model.CategoryInfo
import com.example.model.DiagramType
import com.example.model.GenderFilter
import com.example.model.PoseIdea
import com.example.model.SubFilter
import com.example.ui.theme.CatAnglesAccent
import com.example.ui.theme.CatCoupleAccent
import com.example.ui.theme.CatLightingAccent
import com.example.ui.theme.CatMaternityAccent
import com.example.ui.theme.CatModelAccent
import com.example.ui.theme.CatReelsAccent
import com.example.ui.theme.CatSavedAccent
import com.example.ui.theme.CatWeddingAccent
import com.example.ui.theme.CatWeddingCineAccent

object PoseCatalogPart1 {

    val categories: List<CategoryInfo> = listOf(
        CategoryInfo(
            id = CategoryId.COUPLE_POSES,
            title = "Couple Poses",
            subtitle = "Intimate, candid & playful frames for two",
            accentColor = CatCoupleAccent,
            badgeText = "2 PEOPLE"
        ),
        CategoryInfo(
            id = CategoryId.BRIDE_GROOM,
            title = "Bride & Groom",
            subtitle = "First looks, veil reveals, bouquets & mandap",
            accentColor = CatWeddingAccent,
            badgeText = "WEDDING"
        ),
        CategoryInfo(
            id = CategoryId.MODEL_POSES,
            title = "Model Poses",
            subtitle = "Instagram & editorial looks for girls & boys",
            accentColor = CatModelAccent,
            badgeText = "GIRLS · BOYS",
            supportsGenderFilter = true
        ),
        CategoryInfo(
            id = CategoryId.MATERNITY,
            title = "Maternity",
            subtitle = "Soft, graceful solo & partner bump portraits",
            accentColor = CatMaternityAccent,
            badgeText = "SOLO · PARTNER",
            subFilters = listOf(SubFilter.ALL, SubFilter.SOLO, SubFilter.PARTNER)
        ),
        CategoryInfo(
            id = CategoryId.WEDDING_CINE,
            title = "Wedding Cine",
            subtitle = "Cinematic shots, gimbal moves & drone reveals",
            accentColor = CatWeddingCineAccent,
            badgeText = "CINEMA"
        ),
        CategoryInfo(
            id = CategoryId.REELS_CINE,
            title = "Reels Cine",
            subtitle = "Short-form hooks, transitions & slow-mo",
            accentColor = CatReelsAccent,
            badgeText = "9:16 REELS",
            supportsGenderFilter = true
        ),
        CategoryInfo(
            id = CategoryId.ANGLES_SHOTS,
            title = "Angles & Shots",
            subtitle = "Camera heights, shot sizes & video motion",
            accentColor = CatAnglesAccent,
            badgeText = "TECHNIQUE",
            subFilters = listOf(SubFilter.ALL, SubFilter.ANGLES, SubFilter.SHOT_SIZES, SubFilter.MOVEMENTS)
        ),
        CategoryInfo(
            id = CategoryId.LIGHTING,
            title = "Lighting",
            subtitle = "Golden hour, window, rim, softbox & gels",
            accentColor = CatLightingAccent,
            badgeText = "LIGHT LAB"
        ),
        CategoryInfo(
            id = CategoryId.SAVED,
            title = "Saved Frames",
            subtitle = "Your hearted shoot list ready on location",
            accentColor = CatSavedAccent,
            badgeText = "SHOT LIST"
        )
    )

    val couplePoses: List<PoseIdea> = listOf(
        PoseIdea(
            id = "cp_1",
            categoryId = CategoryId.COUPLE_POSES,
            title = "Forehead Touch & Quiet Breath",
            subtitle = "Timeless intimate close-up",
            framing = "Medium Close-Up · 85mm",
            cameraAngle = "Eye Level · Side Profile",
            cameraHeight = "Eye Height",
            posingDirection = "Have them stand chest-to-chest, bring their foreheads gently together with eyes closed, and rest one hand softly on the partner's cheek or waist.",
            proTip = "Ask them to take one slow breath and whisper something funny—capture the micro-smile half a second before they laugh.",
            diagramType = DiagramType.COUPLE_FOREHEAD_TOUCH,
            tags = listOf("intimate", "romantic", "couple", "close-up", "golden hour"),
            referenceQuery = "romantic couple forehead touch eyes closed portrait photography"
        ),
        PoseIdea(
            id = "cp_2",
            categoryId = CategoryId.COUPLE_POSES,
            title = "Walk & Look Back Together",
            subtitle = "Natural motion & candid chemistry",
            framing = "Full Body · 35mm",
            cameraAngle = "Eye Level · Slight Back",
            cameraHeight = "Waist to Chest Height",
            posingDirection = "Have the couple walk slowly away hand-in-hand, then call one partner's name so they glance back over their shoulder toward the lens while smiling.",
            proTip = "Use continuous AF (AF-C) and at least 1/500s shutter speed so footsteps stay crisp with natural dress movement.",
            diagramType = DiagramType.COUPLE_WALK_LOOK_BACK,
            tags = listOf("candid", "walking", "couple", "outdoor", "motion"),
            referenceQuery = "couple walking holding hands looking back candid photography"
        ),
        PoseIdea(
            id = "cp_3",
            categoryId = CategoryId.COUPLE_POSES,
            title = "Playful Piggyback Laugh",
            subtitle = "High-energy spontaneous joy",
            framing = "Three-Quarter · 50mm",
            cameraAngle = "Slight Low Angle",
            cameraHeight = "Chest Height",
            posingDirection = "One partner hops onto the other's back with arms loosely draped around the shoulders—lean cheeks close together while bouncing lightly forward.",
            proTip = "Keep the background clean like a field or beach horizon so the overlapping limbs read clearly as a clean silhouette.",
            diagramType = DiagramType.COUPLE_PIGGYBACK,
            tags = listOf("playful", "fun", "candid", "couple", "outdoor"),
            referenceQuery = "playful couple piggyback ride laughing photography pose"
        ),
        PoseIdea(
            id = "cp_4",
            categoryId = CategoryId.COUPLE_POSES,
            title = "Warm Wrap Hug from Behind",
            subtitle = "Cozy protective embrace",
            framing = "Medium Shot · 50mm",
            cameraAngle = "Eye Level · 45° Three-Quarter",
            cameraHeight = "Shoulder Height",
            posingDirection = "Front partner leans gently back into the other's chest, arms wrapped around the waist; back partner rests chin lightly near the temple or shoulder.",
            proTip = "Ask the front partner to place their hands over the partner's forearms so both sets of hands look connected and relaxed.",
            diagramType = DiagramType.COUPLE_HUG_BEHIND,
            tags = listOf("intimate", "hug", "warm", "couple", "portrait"),
            referenceQuery = "couple hugging from behind warm romantic portrait photography"
        ),
        PoseIdea(
            id = "cp_5",
            categoryId = CategoryId.COUPLE_POSES,
            title = "Seated Cheek-to-Cheek",
            subtitle = "Relaxed café or bench intimacy",
            framing = "Medium Close-Up · 85mm",
            cameraAngle = "Eye Level",
            cameraHeight = "Seated Eye Height",
            posingDirection = "Seat them side by side on steps, a wall, or a picnic blanket; angle knees together and let one lean their head gently onto the other's shoulder.",
            proTip = "Drop your aperture to f/2.0–f/2.8 so foreground foliage or railings frame the couple with creamy depth.",
            diagramType = DiagramType.COUPLE_SEATED_CHEEK,
            tags = listOf("seated", "cozy", "intimate", "couple"),
            referenceQuery = "couple sitting together leaning head on shoulder cozy portrait photography"
        ),
        PoseIdea(
            id = "cp_6",
            categoryId = CategoryId.COUPLE_POSES,
            title = "Under-Arm Spin & Twirl",
            subtitle = "Dynamic fabric & genuine giggles",
            framing = "Full Body · 35mm",
            cameraAngle = "Slight Low Angle",
            cameraHeight = "Waist Height",
            posingDirection = "Hold one hand high overhead like a slow dance and guide a smooth twirl; fire a burst right as the dress flares out and eyes reconnect.",
            proTip = "Leave extra negative space on the side they spin toward so the frame feels open and cinematic.",
            diagramType = DiagramType.COUPLE_TWIRL_SPIN,
            tags = listOf("playful", "twirl", "dance", "motion", "couple"),
            referenceQuery = "couple spinning twirling dancing outdoor candid photography"
        ),
        PoseIdea(
            id = "cp_7",
            categoryId = CategoryId.COUPLE_POSES,
            title = "Holding Hands Sunset Silhouette",
            subtitle = "Minimalist backlit storytelling",
            framing = "Wide Shot · 35mm",
            cameraAngle = "Low Angle",
            cameraHeight = "Knee to Waist Height",
            posingDirection = "Place them side by side against a bright horizon with slight separation between torsos so their profile, linked hands, and posture stay unmistakable.",
            proTip = "Expose for the brightest sky highlights (-1.5 to -2 EV) and shoot low so their heads rise cleanly above the horizon line.",
            diagramType = DiagramType.COUPLE_SILHOUETTE_HANDS,
            tags = listOf("silhouette", "sunset", "golden hour", "wide", "couple"),
            referenceQuery = "couple holding hands sunset silhouette wide shot photography"
        ),
        PoseIdea(
            id = "cp_8",
            categoryId = CategoryId.COUPLE_POSES,
            title = "Architectural Wall Lean",
            subtitle = "Editorial urban romance",
            framing = "Three-Quarter · 50mm",
            cameraAngle = "Eye Level · Parallel to Wall",
            cameraHeight = "Chest Height",
            posingDirection = "One partner leans their back casually against a textured wall with one foot propped; the other steps in close, resting a forearm beside their shoulder.",
            proTip = "Look for directional side light skimming across the wall texture to give the shot effortless magazine contrast.",
            diagramType = DiagramType.COUPLE_WALL_LEAN,
            tags = listOf("editorial", "urban", "intimate", "wall", "couple"),
            referenceQuery = "couple leaning against wall editorial romantic street photography"
        )
    )

    val brideGroomPoses: List<PoseIdea> = listOf(
        PoseIdea(
            id = "bg_1",
            categoryId = CategoryId.BRIDE_GROOM,
            title = "First Look Tap on Shoulder",
            subtitle = "Unscripted emotional turn-around",
            framing = "Medium Wide · 35mm / 85mm",
            cameraAngle = "Eye Level · 3/4 Side",
            cameraHeight = "Chest Height",
            posingDirection = "Position the groom facing away down a walkway; the bride walks silently up behind him and lightly taps his shoulder as he turns to see her.",
            proTip = "Stand at a 45° angle on the side he will turn toward so you capture both the bride's anticipation and the groom's raw reaction.",
            diagramType = DiagramType.WEDDING_FIRST_LOOK,
            tags = listOf("first look", "emotional", "wedding", "bride", "groom"),
            referenceQuery = "wedding first look bride tapping groom shoulder emotional photography"
        ),
        PoseIdea(
            id = "bg_2",
            categoryId = CategoryId.BRIDE_GROOM,
            title = "Dramatic Flowing Veil Reveal",
            subtitle = "Heroic floating fabric moment",
            framing = "Full Body · 35mm",
            cameraAngle = "Slight Low Angle",
            cameraHeight = "Waist Height",
            posingDirection = "Have the couple touch foreheads or kiss while an assistant lifts the veil edge high off-frame, releases it, and steps out cleanly on a three-count.",
            proTip = "Shoot at 1/1000s in high-speed burst mode with backlight behind the translucent veil so the fabric glows.",
            diagramType = DiagramType.WEDDING_VEIL_REVEAL,
            tags = listOf("veil", "dramatic", "wedding", "hero", "bride", "groom"),
            referenceQuery = "dramatic wedding veil floating reveal couple portrait photography"
        ),
        PoseIdea(
            id = "bg_3",
            categoryId = CategoryId.BRIDE_GROOM,
            title = "Bridal Bouquet Editorial Portrait",
            subtitle = "Graceful classic solo & duo",
            framing = "Medium Shot · 85mm",
            cameraAngle = "Eye Level",
            cameraHeight = "Chin to Eye Height",
            posingDirection = "Hold the bouquet lower near the hip bone rather than chest height so the neckline and bodice stay visible; tilt chin slightly toward the light.",
            proTip = "Have the bride angle her shoulders 30° away from the lens and soften her fingers around the bouquet ribbon.",
            diagramType = DiagramType.WEDDING_BOUQUET_PORTRAIT,
            tags = listOf("bouquet", "bride", "portrait", "editorial", "wedding"),
            referenceQuery = "bride holding bouquet classic editorial wedding portrait photography"
        ),
        PoseIdea(
            id = "bg_4",
            categoryId = CategoryId.BRIDE_GROOM,
            title = "Mandap Wide Architectural Frame",
            subtitle = "Grand symmetry & decor scale",
            framing = "Wide Shot · 24mm",
            cameraAngle = "Eye Level · Centered Symmetry",
            cameraHeight = "Chest Height",
            posingDirection = "Center the couple beneath the mandap canopy facing each other or seated during rituals; align floral pillars evenly on left and right edges.",
            proTip = "Turn on your camera's electronic level and compose symmetrically during a brief pause right after varmala or pheras.",
            diagramType = DiagramType.WEDDING_MANDAP_WIDE,
            tags = listOf("mandap", "wide", "indian wedding", "architecture", "decor"),
            referenceQuery = "indian wedding mandap wide symmetrical shot bride and groom photography"
        ),
        PoseIdea(
            id = "bg_5",
            categoryId = CategoryId.BRIDE_GROOM,
            title = "Classic Royal Dip & Kiss",
            subtitle = "Showstopper celebration frame",
            framing = "Full Body · 35mm",
            cameraAngle = "Slight Low Angle",
            cameraHeight = "Waist Height",
            posingDirection = "Groom plants a wide stable stance, supports firmly behind her mid-back, and dips her 35° while she lifts one heel gracefully and wraps an arm around his neck.",
            proTip = "Keep the dip comfortable—a gentle lean looks far more elegant and natural than an extreme drop.",
            diagramType = DiagramType.WEDDING_ROYAL_DIP,
            tags = listOf("dip", "kiss", "reception", "wedding", "dramatic"),
            referenceQuery = "bride and groom wedding dip kiss portrait photography"
        ),
        PoseIdea(
            id = "bg_6",
            categoryId = CategoryId.BRIDE_GROOM,
            title = "Joyful Aisle Recessional Walk",
            subtitle = "Petal shower & cheering guests",
            framing = "Full Body · 28–35mm",
            cameraAngle = "Eye Level · Front Center",
            cameraHeight = "Chest Height",
            posingDirection = "Have them stride slowly down the center aisle holding hands high or pausing halfway for a quick kiss as guests toss petals.",
            proTip = "Remind them beforehand to walk at half-speed and look at each other—not down at the floor—so every step is frame-worthy.",
            diagramType = DiagramType.WEDDING_AISLE_WALK,
            tags = listOf("aisle", "petals", "candid", "wedding", "recessional"),
            referenceQuery = "bride and groom walking down aisle petals tossing wedding photography"
        ),
        PoseIdea(
            id = "bg_7",
            categoryId = CategoryId.BRIDE_GROOM,
            title = "Under-Veil / Dupatta Intimate Frame",
            subtitle = "Dreamy private cocoon portrait",
            framing = "Close-Up · 50mm",
            cameraAngle = "Eye Level",
            cameraHeight = "Eye Height",
            posingDirection = "Drape the sheer veil or dupatta gently over both of their heads while you step close under the edge so the fabric creates a soft glowing vignette.",
            proTip = "Switch to single-point focus directly on the nearest eye so autofocus does not lock onto the fabric mesh.",
            diagramType = DiagramType.WEDDING_DUPATTA_ADJUST,
            tags = listOf("dupatta", "veil", "intimate", "wedding", "close-up"),
            referenceQuery = "bride and groom under veil dupatta intimate closeup wedding photography"
        ),
        PoseIdea(
            id = "bg_8",
            categoryId = CategoryId.BRIDE_GROOM,
            title = "Hands, Rings & Mehndi Detail",
            subtitle = "Storytelling heirloom close-up",
            framing = "Macro / Close-Up · 85mm",
            cameraAngle = "45° High Angle",
            cameraHeight = "Above Hands",
            posingDirection = "Have the bride rest her ringed hand gently on the groom's lapel or interlaced with his fingers against the embroidered outfit texture.",
            proTip = "Use f/4 instead of wide open f/1.4 so both rings, nails, and textile embroidery stay razor-sharp.",
            diagramType = DiagramType.WEDDING_RING_HANDS,
            tags = listOf("rings", "hands", "detail", "mehndi", "wedding"),
            referenceQuery = "wedding couple hands rings closeup editorial photography"
        )
    )

    val modelPoses: List<PoseIdea> = listOf(
        // Girls
        PoseIdea(
            id = "mp_g1",
            categoryId = CategoryId.MODEL_POSES,
            title = "Over-the-Shoulder Glance",
            subtitle = "Effortless Instagram hero portrait",
            framing = "Medium Close-Up · 85mm",
            cameraAngle = "Eye Level",
            cameraHeight = "Eye Height",
            posingDirection = "Turn torso 70° away from the lens, drop the front shoulder down slightly to elongate the neck, and glance smoothly back over the shoulder.",
            proTip = "Avoid turning the head so far that the nose breaks past the cheek contour—a subtle three-quarter turn is most flattering.",
            diagramType = DiagramType.MODEL_GIRL_OVER_SHOULDER,
            gender = GenderFilter.GIRLS,
            tags = listOf("girls", "instagram", "portrait", "editorial", "model"),
            referenceQuery = "female model over the shoulder glance editorial portrait photography"
        ),
        PoseIdea(
            id = "mp_g2",
            categoryId = CategoryId.MODEL_POSES,
            title = "Staircase Editorial Seat",
            subtitle = "Strong triangular lines & posture",
            framing = "Full Body · 35–50mm",
            cameraAngle = "Slight Low Angle",
            cameraHeight = "Knee Height",
            posingDirection = "Sit on the edge of a step with one knee raised higher than the other, resting one elbow lightly on the higher knee and extending the lower leg diagonally.",
            proTip = "Point the extended toe toward the bottom corner of the frame to lengthen the silhouette naturally.",
            diagramType = DiagramType.MODEL_GIRL_STAIR_SEAT,
            gender = GenderFilter.GIRLS,
            tags = listOf("girls", "seated", "stairs", "fashion", "editorial"),
            referenceQuery = "female fashion model sitting on stairs editorial pose photography"
        ),
        PoseIdea(
            id = "mp_g3",
            categoryId = CategoryId.MODEL_POSES,
            title = "Wind & Hair Toss Candid",
            subtitle = "Vibrant lifestyle movement",
            framing = "Medium Shot · 50mm",
            cameraAngle = "Eye Level",
            cameraHeight = "Chest Height",
            posingDirection = "Ask the model to run fingers gently through the hair near the temple or turn her head briskly toward the light while laughing softly.",
            proTip = "Set shutter speed to 1/1000s+ and shoot with golden backlight so flying strands catch bright rim highlights.",
            diagramType = DiagramType.MODEL_GIRL_HAIR_TOSS,
            gender = GenderFilter.GIRLS,
            tags = listOf("girls", "candid", "hair", "movement", "instagram"),
            referenceQuery = "female model hair toss candid sunlight portrait photography"
        ),
        PoseIdea(
            id = "mp_g4",
            categoryId = CategoryId.MODEL_POSES,
            title = "Wall Lean S-Curve",
            subtitle = "Sculpted high-fashion stance",
            framing = "Three-Quarter · 50mm",
            cameraAngle = "Eye Level",
            cameraHeight = "Waist Height",
            posingDirection = "Rest one shoulder blade lightly against a wall, shift body weight onto the back hip, cross the front ankle softly, and keep one hand near the collarbone or pocket.",
            proTip = "Leave small triangular gaps between arms and waist—negative space instantly defines the silhouette.",
            diagramType = DiagramType.MODEL_GIRL_WALL_CURVE,
            gender = GenderFilter.GIRLS,
            tags = listOf("girls", "wall", "fashion", "editorial", "model"),
            referenceQuery = "female model leaning against wall fashion editorial pose photography"
        ),
        PoseIdea(
            id = "mp_g5",
            categoryId = CategoryId.MODEL_POSES,
            title = "Streetwear Power Stride",
            subtitle = "Confident runway energy outdoors",
            framing = "Full Body · 35mm",
            cameraAngle = "Low Angle",
            cameraHeight = "Hip to Knee Height",
            posingDirection = "Have her walk briskly toward the camera along a street line or crosswalk, letting one hand brush a jacket lapel or sunglasses while keeping eyes sharp ahead.",
            proTip = "Shoot from knee height with a 35mm lens so the stride feels towering and magazine-worthy.",
            diagramType = DiagramType.MODEL_GIRL_POWER_STRIDE,
            gender = GenderFilter.GIRLS,
            tags = listOf("girls", "walking", "streetwear", "low angle", "instagram"),
            referenceQuery = "female street style fashion model walking toward camera low angle photography"
        ),
        // Boys
        PoseIdea(
            id = "mp_b1",
            categoryId = CategoryId.MODEL_POSES,
            title = "Hands-in-Pockets Wall Lean",
            subtitle = "Effortless cool street look",
            framing = "Three-Quarter · 50mm",
            cameraAngle = "Eye Level",
            cameraHeight = "Chest Height",
            posingDirection = "Lean one shoulder against a brick or concrete wall, hook thumbs casually into front pockets (don't bury entire hands), and gaze slightly off-camera.",
            proTip = "Have him push his chin slightly forward and down 1 cm to sharpen the jawline cleanly.",
            diagramType = DiagramType.MODEL_BOY_POCKET_LEAN,
            gender = GenderFilter.BOYS,
            tags = listOf("boys", "street", "casual", "instagram", "model"),
            referenceQuery = "male model leaning against wall thumbs in pockets portrait photography"
        ),
        PoseIdea(
            id = "mp_b2",
            categoryId = CategoryId.MODEL_POSES,
            title = "Jacket Over Shoulder",
            subtitle = "Sharp editorial attitude",
            framing = "Three-Quarter · 85mm",
            cameraAngle = "Slight Low Angle",
            cameraHeight = "Waist Height",
            posingDirection = "Drape a jacket or blazer over one shoulder hooked by two fingers, turn shoulders 45° to the camera, and hold a calm focused look over the front shoulder.",
            proTip = "The lifted elbow creates a strong masculine diagonal—keep the opposite hand relaxed by the thigh or pocket.",
            diagramType = DiagramType.MODEL_BOY_JACKET_SHOULDER,
            gender = GenderFilter.BOYS,
            tags = listOf("boys", "jacket", "editorial", "fashion", "model"),
            referenceQuery = "male model jacket over shoulder fashion editorial photography"
        ),
        PoseIdea(
            id = "mp_b3",
            categoryId = CategoryId.MODEL_POSES,
            title = "Seated Elbow-on-Knee Gaze",
            subtitle = "Grounded intense portrait",
            framing = "Medium Shot · 50mm",
            cameraAngle = "Eye Level",
            cameraHeight = "Seated Eye Height",
            posingDirection = "Sit on a stool or concrete ledge with knees apart, lean torso gently forward resting forearms on thighs, and clasp hands loosely while looking right down the lens.",
            proTip = "Leaning slightly forward toward the camera increases presence and prevents slouching.",
            diagramType = DiagramType.MODEL_BOY_SEATED_ELBOW,
            gender = GenderFilter.BOYS,
            tags = listOf("boys", "seated", "intense", "portrait", "editorial"),
            referenceQuery = "male model sitting leaning forward elbows on knees portrait photography"
        ),
        PoseIdea(
            id = "mp_b4",
            categoryId = CategoryId.MODEL_POSES,
            title = "Watch or Cuff Adjust Candid",
            subtitle = "Purposeful action without stiffness",
            framing = "Medium Shot · 85mm",
            cameraAngle = "Eye Level",
            cameraHeight = "Chest Height",
            posingDirection = "Ask him to glance down and genuinely adjust his watch strap or shirt cuff while stepping slightly forward—gives awkward hands a natural task.",
            proTip = "Shoot half the set looking down at the cuff and half glancing up at the camera for an instant carousel pair.",
            diagramType = DiagramType.MODEL_BOY_WATCH_ADJUST,
            gender = GenderFilter.BOYS,
            tags = listOf("boys", "candid", "watch", "formal", "instagram"),
            referenceQuery = "male model adjusting watch cuff suit portrait photography"
        ),
        PoseIdea(
            id = "mp_b5",
            categoryId = CategoryId.MODEL_POSES,
            title = "Walking Coat Motion Stride",
            subtitle = "Clean urban editorial flow",
            framing = "Full Body · 35mm",
            cameraAngle = "Low Angle",
            cameraHeight = "Knee Height",
            posingDirection = "Walk past a clean architectural backdrop at a steady pace while looking slightly off-frame, letting an open overshirt or coat billow subtly behind.",
            proTip = "Use leading lines from building columns or pavements to pull the viewer's eye directly to the subject.",
            diagramType = DiagramType.MODEL_BOY_WALK_MOTION,
            gender = GenderFilter.BOYS,
            tags = listOf("boys", "walking", "urban", "streetwear", "editorial"),
            referenceQuery = "male fashion model walking street urban coat portrait photography"
        )
    )

    val maternityPoses: List<PoseIdea> = listOf(
        PoseIdea(
            id = "mt_1",
            categoryId = CategoryId.MATERNITY,
            title = "Window Light Bump Silhouette",
            subtitle = "Pure sculptural side profile",
            framing = "Three-Quarter · 50mm",
            cameraAngle = "Eye Level · Pure Side Profile",
            cameraHeight = "Waist to Chest Height",
            posingDirection = "Stand purely sideways to a bright sheer-curtained window, cradle one hand gently above the bump and one underneath, and tilt gaze softly downward.",
            proTip = "Keep the back arm pulled slightly behind the waist so the curve of the lower back and bump silhouette stay completely clear.",
            diagramType = DiagramType.MATERNITY_SOLO_WINDOW,
            subFilter = SubFilter.SOLO,
            tags = listOf("maternity", "solo", "window light", "silhouette", "soft"),
            referenceQuery = "maternity portrait window light side profile silhouette photography"
        ),
        PoseIdea(
            id = "mt_2",
            categoryId = CategoryId.MATERNITY,
            title = "Flowing Gown Breeze Toss",
            subtitle = "Dreamy outdoor goddess frame",
            framing = "Full Body · 35–50mm",
            cameraAngle = "Slight Low Angle",
            cameraHeight = "Waist Height",
            posingDirection = "Angle body 45° with front knee gently bent to show the bump, one hand cradling the belly while an assistant tosses the flowing gown train into golden light.",
            proTip = "Schedule 60 minutes before sunset and position the sun slightly behind her so the chiffon fabric turns translucent gold.",
            diagramType = DiagramType.MATERNITY_SOLO_GOWN_TOSS,
            subFilter = SubFilter.SOLO,
            tags = listOf("maternity", "solo", "gown", "golden hour", "outdoor"),
            referenceQuery = "maternity flowing dress toss golden hour outdoor photography"
        ),
        PoseIdea(
            id = "mt_3",
            categoryId = CategoryId.MATERNITY,
            title = "Close Hands Cradle on Bump",
            subtitle = "Delicate intimate storytelling",
            framing = "Close-Up · 85mm",
            cameraAngle = "Slight High Angle",
            cameraHeight = "Chest Height",
            posingDirection = "Frame tightly on the belly with hands softly cradling the top and base—or resting lightly in a relaxed heart curve—with soft natural side light.",
            proTip = "Keep fingers soft and relaxed rather than pressed flat; shoot at f/2.8 for dreamy falloff across fabric folds.",
            diagramType = DiagramType.MATERNITY_SOLO_HEART_BUMP,
            subFilter = SubFilter.SOLO,
            tags = listOf("maternity", "solo", "close-up", "hands", "bump"),
            referenceQuery = "maternity hands cradling baby bump close up soft light photography"
        ),
        PoseIdea(
            id = "mt_4",
            categoryId = CategoryId.MATERNITY,
            title = "Partner Embrace Over Bump",
            subtitle = "Warm connected duo frame",
            framing = "Medium Shot · 50–85mm",
            cameraAngle = "Eye Level · 45° Angle",
            cameraHeight = "Chest Height",
            posingDirection = "Partner stands gently behind her, wrapping both arms around to rest hands together on the baby bump while pressing a soft kiss to her temple.",
            proTip = "Ask her to lean slightly back into his chest and rest her hands lightly over his wrists for natural connection.",
            diagramType = DiagramType.MATERNITY_PARTNER_BEHIND,
            subFilter = SubFilter.PARTNER,
            tags = listOf("maternity", "partner", "couple", "embrace", "warm"),
            referenceQuery = "maternity couple partner hugging from behind hands on belly photography"
        ),
        PoseIdea(
            id = "mt_5",
            categoryId = CategoryId.MATERNITY,
            title = "Partner Kneeling Kiss on Bump",
            subtitle = "Heartfelt anticipation frame",
            framing = "Three-Quarter · 50mm",
            cameraAngle = "Low / Eye Level to Partner",
            cameraHeight = "Waist Height",
            posingDirection = "Mom stands relaxed in three-quarter profile looking down with a gentle smile while partner kneels smoothly on one knee to kiss the bump.",
            proTip = "Make sure the partner turns slightly toward the camera so you see their profile rather than just the back of their head.",
            diagramType = DiagramType.MATERNITY_PARTNER_KISS_BUMP,
            subFilter = SubFilter.PARTNER,
            tags = listOf("maternity", "partner", "kneeling", "emotional", "couple"),
            referenceQuery = "maternity partner kneeling kissing baby bump portrait photography"
        ),
        PoseIdea(
            id = "mt_6",
            categoryId = CategoryId.MATERNITY,
            title = "Seated Garden Snuggle",
            subtitle = "Comfortable relaxed storytelling",
            framing = "Medium Wide · 35–50mm",
            cameraAngle = "Eye Level",
            cameraHeight = "Seated Eye Height",
            posingDirection = "Seat both on a soft blanket or wooden bench; mom reclines comfortably against partner's chest with legs tucked to the side so the bump profile shines.",
            proTip = "Include seated frames early and often during maternity sessions so mom stays rested and glowing throughout.",
            diagramType = DiagramType.MATERNITY_PARTNER_SEATED,
            subFilter = SubFilter.PARTNER,
            tags = listOf("maternity", "partner", "seated", "garden", "relaxed"),
            referenceQuery = "maternity couple sitting together garden soft portrait photography"
        )
    )
}
