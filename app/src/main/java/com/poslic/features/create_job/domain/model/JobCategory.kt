package com.poslic.features.create_job.domain.model

import androidx.annotation.StringRes
import com.poslic.R

/**
 * Job categories with subcategories.
 * Main categories map to subcategories for hierarchical selection.
 * Tailored for BiH gig economy market.
 */
enum class JobCategory(
    @StringRes val titleResId: Int,
    val subcategories: List<JobSubcategory> = emptyList()
) {
    // 1. Cleaning & Maintenance
    CLEANING(
        titleResId = R.string.category_cleaning,
        subcategories = listOf(
            JobSubcategory.HOME_CLEANING,
            JobSubcategory.OFFICE_CLEANING,
            JobSubcategory.WINDOW_CLEANING,
            JobSubcategory.DEEP_CLEANING,
            JobSubcategory.POST_CONSTRUCTION_CLEANING,
            JobSubcategory.CARPET_UPHOLSTERY_CLEANING
        )
    ),

    // 2. Construction & Renovation (NEW)
    CONSTRUCTION(
        titleResId = R.string.category_construction,
        subcategories = listOf(
            JobSubcategory.PAINTING,
            JobSubcategory.TILING,
            JobSubcategory.MASONRY,
            JobSubcategory.FACADE_WORK,
            JobSubcategory.DRYWALL,
            JobSubcategory.FLOORING
        )
    ),

    // 3. Home Repairs
    REPAIRS(
        titleResId = R.string.category_repairs,
        subcategories = listOf(
            JobSubcategory.PLUMBING,
            JobSubcategory.ELECTRICAL,
            JobSubcategory.CARPENTRY,
            JobSubcategory.LOCKSMITH,
            JobSubcategory.APPLIANCE_REPAIR,
            JobSubcategory.AC_HEATING_SERVICE
        )
    ),

    // 4. Moving & Transport
    MOVING(
        titleResId = R.string.category_moving,
        subcategories = listOf(
            JobSubcategory.LOCAL_MOVING,
            JobSubcategory.FURNITURE_ASSEMBLY,
            JobSubcategory.PACKING,
            JobSubcategory.CARGO_TRANSPORT,
            JobSubcategory.JUNK_REMOVAL,
            JobSubcategory.PASSENGER_TRANSPORT
        )
    ),

    // 5. Delivery & Errands
    DELIVERY(
        titleResId = R.string.category_delivery,
        subcategories = listOf(
            JobSubcategory.PACKAGE_DELIVERY,
            JobSubcategory.GROCERY_SHOPPING,
            JobSubcategory.FOOD_DELIVERY,
            JobSubcategory.EXPRESS_DELIVERY,
            JobSubcategory.ERRANDS
        )
    ),

    // 6. Garden & Outdoor
    GARDENING(
        titleResId = R.string.category_gardening,
        subcategories = listOf(
            JobSubcategory.LAWN_CARE,
            JobSubcategory.TREE_TRIMMING,
            JobSubcategory.PLANTING,
            JobSubcategory.YARD_CLEANUP,
            JobSubcategory.SNOW_REMOVAL,
            JobSubcategory.FENCE_INSTALLATION
        )
    ),

    // 7. IT & Tech Support (NEW)
    IT_TECH(
        titleResId = R.string.category_it_tech,
        subcategories = listOf(
            JobSubcategory.COMPUTER_REPAIR,
            JobSubcategory.SOFTWARE_INSTALLATION,
            JobSubcategory.NETWORK_SETUP,
            JobSubcategory.WEBSITE_CREATION,
            JobSubcategory.PHONE_TABLET_HELP,
            JobSubcategory.TV_AUDIO_SETUP
        )
    ),

    // 8. Tutoring & Education (NEW)
    TUTORING(
        titleResId = R.string.category_tutoring,
        subcategories = listOf(
            JobSubcategory.MATH_TUTORING,
            JobSubcategory.LANGUAGE_TUTORING,
            JobSubcategory.MUSIC_ART_LESSONS,
            JobSubcategory.HOMEWORK_HELP,
            JobSubcategory.SPORTS_TRAINING,
            JobSubcategory.EXAM_PREPARATION
        )
    ),

    // 9. Care & Home Help (NEW)
    CARE(
        titleResId = R.string.category_care,
        subcategories = listOf(
            JobSubcategory.BABYSITTING,
            JobSubcategory.ELDERLY_CARE,
            JobSubcategory.PET_CARE,
            JobSubcategory.DOG_WALKING,
            JobSubcategory.HOME_NURSING,
            JobSubcategory.COMPANIONSHIP
        )
    ),

    // 10. Events & Hospitality (NEW)
    EVENTS(
        titleResId = R.string.category_events,
        subcategories = listOf(
            JobSubcategory.EVENT_HELP,
            JobSubcategory.SERVING,
            JobSubcategory.CATERING,
            JobSubcategory.DECORATION,
            JobSubcategory.PHOTOGRAPHY_VIDEO,
            JobSubcategory.DJ_MUSIC
        )
    ),

    // 11. Other
    OTHER(
        titleResId = R.string.category_other,
        subcategories = listOf(
            JobSubcategory.GENERAL_HELP,
            JobSubcategory.SEASONAL_WORK,
            JobSubcategory.PHYSICAL_LABOR,
            JobSubcategory.AGRICULTURAL_WORK
        )
    )
}

/**
 * Job subcategories grouped by main category.
 */
enum class JobSubcategory(@StringRes val titleResId: Int) {
    // ===== CLEANING =====
    HOME_CLEANING(R.string.subcategory_home_cleaning),
    OFFICE_CLEANING(R.string.subcategory_office_cleaning),
    WINDOW_CLEANING(R.string.subcategory_window_cleaning),
    DEEP_CLEANING(R.string.subcategory_deep_cleaning),
    POST_CONSTRUCTION_CLEANING(R.string.subcategory_post_construction_cleaning),
    CARPET_UPHOLSTERY_CLEANING(R.string.subcategory_carpet_upholstery_cleaning),

    // ===== CONSTRUCTION =====
    PAINTING(R.string.subcategory_painting),
    TILING(R.string.subcategory_tiling),
    MASONRY(R.string.subcategory_masonry),
    FACADE_WORK(R.string.subcategory_facade_work),
    DRYWALL(R.string.subcategory_drywall),
    FLOORING(R.string.subcategory_flooring),

    // ===== REPAIRS =====
    PLUMBING(R.string.subcategory_plumbing),
    ELECTRICAL(R.string.subcategory_electrical),
    CARPENTRY(R.string.subcategory_carpentry),
    LOCKSMITH(R.string.subcategory_locksmith),
    APPLIANCE_REPAIR(R.string.subcategory_appliance_repair),
    AC_HEATING_SERVICE(R.string.subcategory_ac_heating_service),

    // ===== MOVING =====
    LOCAL_MOVING(R.string.subcategory_local_moving),
    FURNITURE_ASSEMBLY(R.string.subcategory_furniture_assembly),
    PACKING(R.string.subcategory_packing),
    CARGO_TRANSPORT(R.string.subcategory_cargo_transport),
    JUNK_REMOVAL(R.string.subcategory_junk_removal),
    PASSENGER_TRANSPORT(R.string.subcategory_passenger_transport),

    // ===== DELIVERY =====
    PACKAGE_DELIVERY(R.string.subcategory_package_delivery),
    GROCERY_SHOPPING(R.string.subcategory_grocery_shopping),
    FOOD_DELIVERY(R.string.subcategory_food_delivery),
    EXPRESS_DELIVERY(R.string.subcategory_express_delivery),
    ERRANDS(R.string.subcategory_errands),

    // ===== GARDENING =====
    LAWN_CARE(R.string.subcategory_lawn_care),
    TREE_TRIMMING(R.string.subcategory_tree_trimming),
    PLANTING(R.string.subcategory_planting),
    YARD_CLEANUP(R.string.subcategory_yard_cleanup),
    SNOW_REMOVAL(R.string.subcategory_snow_removal),
    FENCE_INSTALLATION(R.string.subcategory_fence_installation),

    // ===== IT & TECH =====
    COMPUTER_REPAIR(R.string.subcategory_computer_repair),
    SOFTWARE_INSTALLATION(R.string.subcategory_software_installation),
    NETWORK_SETUP(R.string.subcategory_network_setup),
    WEBSITE_CREATION(R.string.subcategory_website_creation),
    PHONE_TABLET_HELP(R.string.subcategory_phone_tablet_help),
    TV_AUDIO_SETUP(R.string.subcategory_tv_audio_setup),

    // ===== TUTORING =====
    MATH_TUTORING(R.string.subcategory_math_tutoring),
    LANGUAGE_TUTORING(R.string.subcategory_language_tutoring),
    MUSIC_ART_LESSONS(R.string.subcategory_music_art_lessons),
    HOMEWORK_HELP(R.string.subcategory_homework_help),
    SPORTS_TRAINING(R.string.subcategory_sports_training),
    EXAM_PREPARATION(R.string.subcategory_exam_preparation),

    // ===== CARE =====
    BABYSITTING(R.string.subcategory_babysitting),
    ELDERLY_CARE(R.string.subcategory_elderly_care),
    PET_CARE(R.string.subcategory_pet_care),
    DOG_WALKING(R.string.subcategory_dog_walking),
    HOME_NURSING(R.string.subcategory_home_nursing),
    COMPANIONSHIP(R.string.subcategory_companionship),

    // ===== EVENTS =====
    EVENT_HELP(R.string.subcategory_event_help),
    SERVING(R.string.subcategory_serving),
    CATERING(R.string.subcategory_catering),
    DECORATION(R.string.subcategory_decoration),
    PHOTOGRAPHY_VIDEO(R.string.subcategory_photography_video),
    DJ_MUSIC(R.string.subcategory_dj_music),

    // ===== OTHER =====
    GENERAL_HELP(R.string.subcategory_general_help),
    SEASONAL_WORK(R.string.subcategory_seasonal_work),
    PHYSICAL_LABOR(R.string.subcategory_physical_labor),
    AGRICULTURAL_WORK(R.string.subcategory_agricultural_work)
}
