package com.poslic.features.home.domain.model

import com.poslic.features.create_job.domain.model.JobCategory
import com.poslic.features.create_job.domain.model.JobSubcategory

/**
 * Filters for home screen job discovery.
 * Supports multi-select hierarchical filtering for both categories and locations:
 * - Multiple categories can be selected
 * - Multiple subcategories can be selected across different categories
 * - If a category has no subcategories selected, all its subcategories are included
 * - Multiple entities, cantons, regions, and municipalities can be selected
 */
data class HomeFilters(
    val categories: Set<JobCategory> = emptySet(),
    val subcategories: Set<JobSubcategory> = emptySet(),
    // Multi-select location filters
    val locationEntities: Set<String> = emptySet(),
    val locationCantons: Set<String> = emptySet(),
    val locationRegions: Set<String> = emptySet(),
    val locationMunicipalities: Set<String> = emptySet()
) {
    fun hasActiveFilters(): Boolean {
        return categories.isNotEmpty() || locationEntities.isNotEmpty()
    }

    fun getActiveFilterCount(): Int {
        var count = 0
        if (categories.isNotEmpty()) count++
        if (locationEntities.isNotEmpty()) count++
        return count
    }
}
