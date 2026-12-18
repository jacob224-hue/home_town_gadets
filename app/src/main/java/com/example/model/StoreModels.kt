package com.example.model

import androidx.annotation.DrawableRes

enum class ProductGroup {
    PHONES,
    ACCESSORIES
}

enum class PriceRangeFilter(val label: String) {
    UNDER_100K("UGX 0 - 100k"),
    FROM_100K_TO_500K("UGX 100k - 500k"),
    FROM_500K_TO_1500K("UGX 500k - 1.5M"),
    OVER_1500K("Over UGX 1.5M")
}

enum class SortOption(val label: String) {
    RATINGS("Ratings"),
    PRICE_LOW_TO_HIGH("Price: Low to High"),
    PRICE_HIGH_TO_LOW("Price: High to Low")
}

data class Product(
    val id: String,
    val name: String,
    val category: String,
    val group: ProductGroup,
    val brandTags: List<String>,
    val priceUgx: Long,
    val rating: Float,
    val reviewCountLabel: String,
    val soldCountLabel: String,
    val location: String,
    val colorName: String,
    @param:DrawableRes val imageRes: Int
)

enum class CategoryActionType {
    FILTER_PRODUCTS,
    OPEN_REPAIRS
}

enum class CategoryIconKind {
    SMARTPHONE,
    HEADPHONES,
    WATCH,
    BATTERY,
    REPAIR
}

data class CategoryItem(
    val name: String,
    val iconKind: CategoryIconKind,
    val actionType: CategoryActionType
)

enum class RepairIconKind {
    SCREEN,
    BATTERY,
    CAMERA,
    SPEAKER,
    CHARGING_PORT,
    WATER_DAMAGE
}

data class RepairServiceItem(
    val name: String,
    val description: String,
    val iconKind: RepairIconKind
)

data class CartItem(
    val product: Product,
    val quantity: Int
)

data class RepairBookingState(
    val fullName: String = "",
    val phoneNumber: String = "",
    val phoneBrand: String = "",
    val phoneModel: String = "",
    val repairType: String = "",
    val problem: String = "",
    val statusMessage: String? = null,
    val isError: Boolean = false
)

data class AuthUiState(
    val currentUserEmail: String? = null,
    val currentUserName: String? = null,
    val rememberMe: Boolean = false,
    val statusMessage: String? = null,
    val isError: Boolean = false,
    val resetLinkSent: Boolean = false
)
