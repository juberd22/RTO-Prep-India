package org.rtolibre.app.data

enum class AppLanguage(val code: String, val displayName: String, val nativeName: String) {
    ENGLISH("en", "English", "English"),
    HINDI("hi", "Hindi", "हिन्दी");

    companion object {
        fun fromCode(code: String): AppLanguage =
            entries.firstOrNull { it.code == code } ?: ENGLISH
    }
}

enum class ThemeMode(val key: String) {
    SYSTEM("system"),
    LIGHT("light"),
    DARK("dark");

    companion object {
        fun fromKey(key: String): ThemeMode =
            entries.firstOrNull { it.key == key } ?: SYSTEM
    }
}

data class LocalizedText(
    val en: String,
    val hi: String
) {
    fun get(lang: AppLanguage): String = when (lang) {
        AppLanguage.ENGLISH -> en
        AppLanguage.HINDI -> hi
    }
}

enum class QuestionCategory(val label: LocalizedText) {
    TRAFFIC_RULES(LocalizedText("Traffic Rules", "यातायात नियम")),
    ROAD_SIGNS(LocalizedText("Road Signs", "सड़क संकेत")),
    SAFETY(LocalizedText("Safety & Conduct", "सुरक्षा और आचरण")),
    DOCUMENTS(LocalizedText("Documents & Licence", "दस्तावेज़ और लाइसेंस")),
    PENALTIES(LocalizedText("Fines & Laws", "जुर्माना और कानून"))
}

enum class SignType(val label: LocalizedText) {
    MANDATORY(LocalizedText("Mandatory", "अनिवार्य")),
    CAUTIONARY(LocalizedText("Cautionary", "चेतावनी")),
    INFORMATORY(LocalizedText("Informatory", "सूचनात्मक"))
}

enum class RoadSignId {
    // Mandatory (42)
    STOP,
    GIVE_WAY,
    NO_ENTRY,
    ONE_WAY,
    ONE_WAY_LEFT,
    NO_PARKING,
    NO_STOPPING,
    NO_LEFT_TURN,
    NO_RIGHT_TURN,
    NO_U_TURN,
    NO_OVERTAKING,
    NO_HORN,
    SPEED_LIMIT_20,
    SPEED_LIMIT_30,
    SPEED_LIMIT_40,
    SPEED_LIMIT_50,
    SPEED_LIMIT_60,
    SPEED_LIMIT_80,
    COMPULSORY_STRAIGHT,
    COMPULSORY_LEFT,
    COMPULSORY_RIGHT,
    COMPULSORY_KEEP_LEFT,
    COMPULSORY_KEEP_RIGHT,
    COMPULSORY_AHEAD_OR_LEFT,
    COMPULSORY_AHEAD_OR_RIGHT,
    COMPULSORY_HORN,
    COMPULSORY_MINIMUM_SPEED_30,
    COMPULSORY_CYCLE_TRACK,
    RESTRICTION_ENDS,
    PEDESTRIANS_PROHIBITED,
    NO_TRUCKS,
    NO_BULLOCK_CARTS,
    NO_HAND_CARTS,
    NO_CYCLES,
    NO_TONGAS,
    NO_MOTOR_VEHICLES,
    NO_ALL_MOTOR_VEHICLES,
    WIDTH_LIMIT_2M,
    HEIGHT_LIMIT_3_5M,
    LENGTH_LIMIT_10M,
    LOAD_LIMIT_5T,
    AXLE_LOAD_LIMIT_4T,

    // Cautionary (43)
    LEFT_HAND_CURVE,
    RIGHT_HAND_CURVE,
    LEFT_HAIRPIN_BEND,
    RIGHT_HAIRPIN_BEND,
    LEFT_REVERSE_BEND,
    RIGHT_REVERSE_BEND,
    STEEP_ASCENT,
    STEEP_DESCENT,
    NARROW_ROAD,
    ROAD_WIDENS,
    NARROW_BRIDGE,
    CROSS_ROAD,
    T_INTERSECTION,
    Y_INTERSECTION,
    SIDE_ROAD_LEFT,
    SIDE_ROAD_RIGHT,
    PEDESTRIAN_CROSSING,
    SCHOOL_AHEAD,
    MEN_AT_WORK,
    SPEED_BREAKER,
    ROUNDABOUT,
    SLIPPERY_ROAD,
    TRAFFIC_SIGNALS_AHEAD,
    FALLING_ROCKS,
    CATTLE_CROSSING,
    GUARDED_LEVEL_CROSSING,
    UNGUARDED_LEVEL_CROSSING,
    DANGEROUS_DIP,
    LOOSE_GRAVEL,
    BARRIER_AHEAD,
    FERRY,
    QUAY_SIDE_RIVER_BANK,
    OVERHEAD_CABLE,
    MAJOR_ROAD_AHEAD,
    STAGGERED_INTERSECTION_LEFT,
    STAGGERED_INTERSECTION_RIGHT,
    GAP_IN_MEDIAN,
    TWO_WAY_OPERATION,
    CROSS_TWO_WAY_TRAFFIC,
    ROUGH_ROAD,
    CYCLE_CROSSING,
    WILD_ANIMALS,
    RUMBLE_STRIP,

    // Informatory (23)
    HOSPITAL,
    PETROL_PUMP,
    PARKING,
    FIRST_AID,
    NO_THROUGH_ROAD,
    EATING_PLACE,
    LIGHT_REFRESHMENT,
    RESTING_PLACE,
    TELEPHONE,
    PARKING_SCOOTER,
    PARKING_CYCLE,
    BUS_STOP,
    TAXI_STAND,
    AUTO_RICKSHAW_STAND,
    PARKING_CAR,
    PARKING_BOTH_SIDES,
    PEDESTRIAN_SUBWAY,
    FOOT_OVER_BRIDGE,
    PUBLIC_TOILET,
    REPAIR_FACILITY,
    NO_THROUGH_SIDE_ROAD,
    FLOOD_GAUGE,
    EMERGENCY_SOS
}

data class Question(
    val id: Int,
    val category: QuestionCategory,
    val text: LocalizedText,
    val options: List<LocalizedText>,
    val correctIndex: Int,
    val explanation: LocalizedText,
    val signId: RoadSignId? = null
)

data class RoadSign(
    val id: RoadSignId,
    val type: SignType,
    val name: LocalizedText,
    val description: LocalizedText
)

data class StateRtoInfo(
    val code: String,
    val name: LocalizedText,
    val sampleCodes: List<String>,
    val capital: LocalizedText
)

data class DrivingLaw(
    val title: LocalizedText,
    val section: String,
    val penalty: LocalizedText,
    val detail: LocalizedText
)

data class ExamResult(
    val id: Long,
    val timestampMillis: Long,
    val score: Int,
    val total: Int,
    val passed: Boolean,
    val timeTakenSeconds: Int
)

data class AppPreferences(
    val language: AppLanguage = AppLanguage.ENGLISH,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val bookmarkedIds: Set<Int> = emptySet(),
    val practicedCount: Int = 0,
    val practiceCorrectCount: Int = 0,
    val examHistory: List<ExamResult> = emptyList()
)
