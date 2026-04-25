package com.example.placetogo_idn.domain.model

enum class PlaceCategory(val displayName: String) {
    WISATA("Wisata"),
    KULINER("Kuliner"),
    CAFE("Café"),
    NONGKRONG("Nongkrong"),
    WFC("Work from Café"),
    HIBURAN("Hiburan"),
    BELANJA("Belanja")
}

enum class PriceRange(val displayName: String, val label: String) {
    FREE("Gratis", "FREE"),
    CHEAP("Murah", "< 50K"),
    MODERATE("Sedang", "50K–200K"),
    EXPENSIVE("Mahal", "> 200K")
}

data class Place(
    val id: String,
    val provinceId: String,
    val name: String,
    val category: PlaceCategory,
    val description: String,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val imageUrl: String,
    val rating: Float,
    val reviewCount: Int,
    val priceRange: PriceRange,
    val distanceKm: Double,
    val isBookmarked: Boolean = false,
    val tags: List<String>
)
