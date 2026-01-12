package com.poslic.features.profile.domain.model

data class AddressSuggestion(
    val displayAddress: String,
    val name: String,
    val street: String,
    val houseNumber: String,
    val city: String,
    val state: String,
    val country: String,
    val postcode: String,
    val latitude: Double,
    val longitude: Double
)
