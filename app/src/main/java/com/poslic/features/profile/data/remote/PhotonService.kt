package com.poslic.features.profile.data.remote

import android.util.Log
import com.poslic.features.profile.data.PhotonDataConstants
import com.poslic.features.profile.domain.model.AddressSuggestion
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.HttpUrl.Companion.toHttpUrl
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject

class PhotonService(
    private val okHttpClient: OkHttpClient
) {
    suspend fun searchAddresses(query: String): List<AddressSuggestion> = withContext(Dispatchers.IO) {
        if (query.isBlank()) return@withContext emptyList()

        try {
            val url = PhotonDataConstants.BASE_URL.toHttpUrl()
                .newBuilder()
                .addPathSegments(PhotonDataConstants.API_PATH.trimStart('/'))
                .addQueryParameter(PhotonDataConstants.PARAM_QUERY, query)
                .addQueryParameter(PhotonDataConstants.PARAM_LIMIT, PhotonDataConstants.DEFAULT_LIMIT.toString())
                .addQueryParameter(PhotonDataConstants.PARAM_BBOX, PhotonDataConstants.BIH_BBOX)
                .build()

            val request = Request.Builder()
                .url(url)
                .get()
                .build()

            val response = okHttpClient.newCall(request).execute()

            if (!response.isSuccessful) {
                Log.e(PhotonDataConstants.LOG_TAG, "HTTP error: ${response.code}")
                return@withContext emptyList()
            }

            val responseBody = response.body?.string() ?: return@withContext emptyList()
            parseResponse(responseBody)
        } catch (e: Exception) {
            Log.e(PhotonDataConstants.LOG_TAG, PhotonDataConstants.LOG_SEARCH_ERROR, e)
            emptyList()
        }
    }

    private fun parseResponse(json: String): List<AddressSuggestion> {
        return try {
            val jsonObject = JSONObject(json)
            val features = jsonObject.optJSONArray(PhotonDataConstants.KEY_FEATURES)
                ?: return emptyList()

            val suggestions = mutableListOf<AddressSuggestion>()

            for (i in 0 until features.length()) {
                val feature = features.getJSONObject(i)
                val properties = feature.optJSONObject(PhotonDataConstants.KEY_PROPERTIES)
                    ?: continue

                val name = properties.optString(PhotonDataConstants.KEY_NAME, "")
                val street = properties.optString(PhotonDataConstants.KEY_STREET, "")
                val houseNumber = properties.optString(PhotonDataConstants.KEY_HOUSE_NUMBER, "")
                val city = properties.optString(PhotonDataConstants.KEY_CITY, "")
                val state = properties.optString(PhotonDataConstants.KEY_STATE, "")
                val country = properties.optString(PhotonDataConstants.KEY_COUNTRY, "")
                val postcode = properties.optString(PhotonDataConstants.KEY_POSTCODE, "")

                // Build display address
                val displayAddress = buildDisplayAddress(name, street, houseNumber, city, state, country)
                if (displayAddress.isBlank()) continue

                // Get coordinates
                val geometry = feature.optJSONObject(PhotonDataConstants.KEY_GEOMETRY)
                val coordinates = geometry?.optJSONArray(PhotonDataConstants.KEY_COORDINATES)
                val longitude = coordinates?.optDouble(0) ?: 0.0
                val latitude = coordinates?.optDouble(1) ?: 0.0

                suggestions.add(
                    AddressSuggestion(
                        displayAddress = displayAddress,
                        name = name,
                        street = street,
                        houseNumber = houseNumber,
                        city = city,
                        state = state,
                        country = country,
                        postcode = postcode,
                        latitude = latitude,
                        longitude = longitude
                    )
                )
            }

            suggestions
        } catch (e: Exception) {
            Log.e(PhotonDataConstants.LOG_TAG, PhotonDataConstants.LOG_PARSE_ERROR, e)
            emptyList()
        }
    }

    private fun buildDisplayAddress(
        name: String,
        street: String,
        houseNumber: String,
        city: String,
        state: String,
        country: String
    ): String {
        val parts = mutableListOf<String>()

        // Add street with house number or name
        val streetPart = if (street.isNotBlank()) {
            if (houseNumber.isNotBlank()) "$street $houseNumber" else street
        } else if (name.isNotBlank()) {
            name
        } else {
            ""
        }

        if (streetPart.isNotBlank()) {
            parts.add(streetPart)
        }

        // Add city
        if (city.isNotBlank()) {
            parts.add(city)
        }

        // Add state if different from city
        if (state.isNotBlank() && state != city) {
            parts.add(state)
        }

        // Add country
        if (country.isNotBlank()) {
            parts.add(country)
        }

        return parts.joinToString(", ")
    }
}
