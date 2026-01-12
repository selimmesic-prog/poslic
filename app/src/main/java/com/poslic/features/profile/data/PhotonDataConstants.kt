package com.poslic.features.profile.data

object PhotonDataConstants {
    const val BASE_URL = "https://photon.komoot.io"
    const val API_PATH = "/api/"

    // Query parameters
    const val PARAM_QUERY = "q"
    const val PARAM_LIMIT = "limit"
    const val PARAM_LANG = "lang"
    const val PARAM_BBOX = "bbox"

    // Default values
    const val DEFAULT_LIMIT = 5
    const val DEFAULT_LANG = "default"

    // BiH bounding box (approximate: minLon, minLat, maxLon, maxLat)
    const val BIH_BBOX = "15.7,42.5,19.7,45.3"

    // JSON keys
    const val KEY_FEATURES = "features"
    const val KEY_PROPERTIES = "properties"
    const val KEY_NAME = "name"
    const val KEY_STREET = "street"
    const val KEY_HOUSE_NUMBER = "housenumber"
    const val KEY_CITY = "city"
    const val KEY_STATE = "state"
    const val KEY_COUNTRY = "country"
    const val KEY_POSTCODE = "postcode"
    const val KEY_GEOMETRY = "geometry"
    const val KEY_COORDINATES = "coordinates"

    // Log messages
    const val LOG_TAG = "PhotonService"
    const val LOG_SEARCH_ERROR = "Error searching addresses"
    const val LOG_PARSE_ERROR = "Error parsing Photon response"
}
