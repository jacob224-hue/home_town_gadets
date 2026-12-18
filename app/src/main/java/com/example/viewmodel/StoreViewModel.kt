package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.R
import com.example.model.AuthUiState
import com.example.model.CartItem
import com.example.model.CategoryActionType
import com.example.model.CategoryIconKind
import com.example.model.CategoryItem
import com.example.model.PriceRangeFilter
import com.example.model.Product
import com.example.model.ProductGroup
import com.example.model.RepairBookingState
import com.example.model.RepairIconKind
import com.example.model.RepairServiceItem
import com.example.model.SortOption
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import java.text.NumberFormat
import java.util.Locale

class StoreViewModel : ViewModel() {

    val categories: List<CategoryItem> = listOf(
        CategoryItem("iPhones", CategoryIconKind.SMARTPHONE, CategoryActionType.FILTER_PRODUCTS),
        CategoryItem("Samsung", CategoryIconKind.SMARTPHONE, CategoryActionType.FILTER_PRODUCTS),
        CategoryItem("Tecno", CategoryIconKind.SMARTPHONE, CategoryActionType.FILTER_PRODUCTS),
        CategoryItem("Infinix", CategoryIconKind.SMARTPHONE, CategoryActionType.FILTER_PRODUCTS),
        CategoryItem("Accessories", CategoryIconKind.HEADPHONES, CategoryActionType.FILTER_PRODUCTS),
        CategoryItem("Smart Watches", CategoryIconKind.WATCH, CategoryActionType.FILTER_PRODUCTS),
        CategoryItem("Power Banks", CategoryIconKind.BATTERY, CategoryActionType.FILTER_PRODUCTS),
        CategoryItem("Phone Repairs", CategoryIconKind.REPAIR, CategoryActionType.OPEN_REPAIRS)
    )

    val availableColors: List<String> = listOf("Black", "Blue", "Silver")

    val repairServices: List<RepairServiceItem> = listOf(
        RepairServiceItem(
            name = "Screen Replacement",
            description = "Professional replacement of damaged or cracked phone screens.",
            iconKind = RepairIconKind.SCREEN
        ),
        RepairServiceItem(
            name = "Battery Replacement",
            description = "Replace weak batteries and restore battery performance.",
            iconKind = RepairIconKind.BATTERY
        ),
        RepairServiceItem(
            name = "Camera Repair",
            description = "Fix damaged front and rear phone cameras.",
            iconKind = RepairIconKind.CAMERA
        ),
        RepairServiceItem(
            name = "Speaker Repair",
            description = "Repair microphone, speaker and sound problems.",
            iconKind = RepairIconKind.SPEAKER
        ),
        RepairServiceItem(
            name = "Charging Port Repair",
            description = "Fix charging problems and damaged charging ports.",
            iconKind = RepairIconKind.CHARGING_PORT
        ),
        RepairServiceItem(
            name = "Water Damage Repair",
            description = "Professional inspection and repair of liquid-damaged phones.",
            iconKind = RepairIconKind.WATER_DAMAGE
        )
    )

    val phoneBrands: List<String> = listOf(
        "Apple", "Samsung", "Tecno", "Infinix", "Redmi", "Other"
    )

    val repairTypeOptions: List<String> = listOf(
        "Screen Replacement",
        "Battery Replacement",
        "Camera Repair",
        "Speaker Repair",
        "Charging Port Repair",
        "Water Damage Repair",
        "Other"
    )

    private val allProducts: List<Product> = listOf(
        Product(
            id = "iphone-13",
            name = "iPhone 13",
            category = "Apple Smartphone",
            group = ProductGroup.PHONES,
            brandTags = listOf("Phones", "iPhones", "Apple"),
            priceUgx = 1850000L,
            rating = 4.9f,
            reviewCountLabel = "128",
            soldCountLabel = "100+",
            location = "Kampala",
            colorName = "Blue",
            imageRes = R.drawable.img_iphone_13
        ),
        Product(
            id = "samsung-galaxy",
            name = "Samsung Galaxy",
            category = "Samsung Smartphone",
            group = ProductGroup.PHONES,
            brandTags = listOf("Phones", "Samsung"),
            priceUgx = 1200000L,
            rating = 4.8f,
            reviewCountLabel = "94",
            soldCountLabel = "85",
            location = "Kampala",
            colorName = "Silver",
            imageRes = R.drawable.img_samsung_galaxy
        ),
        Product(
            id = "wireless-headphones",
            name = "Wireless Headphones",
            category = "Phone Accessories",
            group = ProductGroup.ACCESSORIES,
            brandTags = listOf("Accessories"),
            priceUgx = 85000L,
            rating = 4.7f,
            reviewCountLabel = "62",
            soldCountLabel = "210",
            location = "Kampala",
            colorName = "Black",
            imageRes = R.drawable.img_wireless_headphones
        ),
        Product(
            id = "smart-watch",
            name = "Smart Watch",
            category = "Wearable Technology",
            group = ProductGroup.ACCESSORIES,
            brandTags = listOf("Accessories", "Smart Watches"),
            priceUgx = 150000L,
            rating = 4.8f,
            reviewCountLabel = "47",
            soldCountLabel = "140",
            location = "Kampala",
            colorName = "Black",
            imageRes = R.drawable.img_smart_watch
        )
    )

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedFilter = MutableStateFlow<String?>(null)
    val selectedFilter: StateFlow<String?> = _selectedFilter.asStateFlow()

    private val _selectedPriceRange = MutableStateFlow<PriceRangeFilter?>(null)
    val selectedPriceRange: StateFlow<PriceRangeFilter?> = _selectedPriceRange.asStateFlow()

    private val _selectedColor = MutableStateFlow<String?>(null)
    val selectedColor: StateFlow<String?> = _selectedColor.asStateFlow()

    private val _minRating = MutableStateFlow<Float?>(null)
    val minRating: StateFlow<Float?> = _minRating.asStateFlow()

    private val _sortOption = MutableStateFlow(SortOption.RATINGS)
    val sortOption: StateFlow<SortOption> = _sortOption.asStateFlow()

    private val _wishlistIds = MutableStateFlow<Set<String>>(setOf("iphone-13"))
    val wishlistIds: StateFlow<Set<String>> = _wishlistIds.asStateFlow()

    val filteredProducts: StateFlow<List<Product>> = combine(
        _searchQuery,
        _selectedFilter,
        _selectedPriceRange,
        _selectedColor,
        _minRating,
        _sortOption
    ) { values ->
        val query = (values[0] as String).trim().lowercase()
        val filter = values[1] as String?
        val priceRange = values[2] as PriceRangeFilter?
        val color = values[3] as String?
        val ratingFloor = values[4] as Float?
        val sort = values[5] as SortOption

        val filtered = allProducts.filter { product ->
            val matchesFilter = when (filter) {
                null -> true
                "Phones" -> product.group == ProductGroup.PHONES
                "Accessories" -> product.group == ProductGroup.ACCESSORIES
                else -> product.brandTags.any { it.equals(filter, ignoreCase = true) }
            }
            val matchesQuery = query.isEmpty() ||
                product.name.lowercase().contains(query) ||
                product.category.lowercase().contains(query) ||
                product.brandTags.any { it.lowercase().contains(query) }
            val matchesPrice = when (priceRange) {
                null -> true
                PriceRangeFilter.UNDER_100K -> product.priceUgx < 100_000L
                PriceRangeFilter.FROM_100K_TO_500K -> product.priceUgx in 100_000L..500_000L
                PriceRangeFilter.FROM_500K_TO_1500K -> product.priceUgx in 500_001L..1_500_000L
                PriceRangeFilter.OVER_1500K -> product.priceUgx > 1_500_000L
            }
            val matchesColor = color == null || product.colorName.equals(color, ignoreCase = true)
            val matchesRating = ratingFloor == null || product.rating >= ratingFloor
            matchesFilter && matchesQuery && matchesPrice && matchesColor && matchesRating
        }

        when (sort) {
            SortOption.RATINGS -> filtered.sortedByDescending { it.rating }
            SortOption.PRICE_LOW_TO_HIGH -> filtered.sortedBy { it.priceUgx }
            SortOption.PRICE_HIGH_TO_LOW -> filtered.sortedByDescending { it.priceUgx }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = allProducts
    )

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    val totalCartItems: StateFlow<Int> = _cartItems.map { items ->
        items.sumOf { it.quantity }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = 0
    )

    val totalCartPriceUgx: StateFlow<Long> = _cartItems.map { items ->
        items.sumOf { it.product.priceUgx * it.quantity }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.Eagerly,
        initialValue = 0L
    )

    private val _repairBooking = MutableStateFlow(RepairBookingState())
    val repairBooking: StateFlow<RepairBookingState> = _repairBooking.asStateFlow()

    private val _authState = MutableStateFlow(AuthUiState())
    val authState: StateFlow<AuthUiState> = _authState.asStateFlow()

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectCategoryFilter(filter: String?) {
        _selectedFilter.value = if (_selectedFilter.value == filter) null else filter
    }

    fun setExplicitFilter(filter: String?) {
        _selectedFilter.value = filter
    }

    fun togglePriceRange(range: PriceRangeFilter) {
        _selectedPriceRange.value = if (_selectedPriceRange.value == range) null else range
    }

    fun toggleColorFilter(color: String) {
        _selectedColor.value = if (_selectedColor.value == color) null else color
    }

    fun toggleMinRating(rating: Float) {
        _minRating.value = if (_minRating.value == rating) null else rating
    }

    fun setSortOption(option: SortOption) {
        _sortOption.value = option
    }

    fun clearAllFilters() {
        _searchQuery.value = ""
        _selectedFilter.value = null
        _selectedPriceRange.value = null
        _selectedColor.value = null
        _minRating.value = null
    }

    fun toggleWishlist(productId: String) {
        _wishlistIds.update { current ->
            if (productId in current) current - productId else current + productId
        }
    }

    fun addToCart(product: Product) {
        _cartItems.update { current ->
            val existing = current.find { it.product.name == product.name }
            if (existing != null) {
                current.map {
                    if (it.product.name == product.name) {
                        it.copy(quantity = it.quantity + 1)
                    } else {
                        it
                    }
                }
            } else {
                current + CartItem(product = product, quantity = 1)
            }
        }
    }

    fun removeFromCart(productName: String) {
        _cartItems.update { current ->
            current.filterNot { it.product.name == productName }
        }
    }

    fun clearCart() {
        _cartItems.value = emptyList()
    }

    fun preselectRepairType(repairType: String) {
        _repairBooking.update {
            it.copy(repairType = repairType, statusMessage = null, isError = false)
        }
    }

    fun updateRepairForm(
        fullName: String = _repairBooking.value.fullName,
        phoneNumber: String = _repairBooking.value.phoneNumber,
        phoneBrand: String = _repairBooking.value.phoneBrand,
        phoneModel: String = _repairBooking.value.phoneModel,
        repairType: String = _repairBooking.value.repairType,
        problem: String = _repairBooking.value.problem
    ) {
        _repairBooking.update {
            it.copy(
                fullName = fullName,
                phoneNumber = phoneNumber,
                phoneBrand = phoneBrand,
                phoneModel = phoneModel,
                repairType = repairType,
                problem = problem,
                statusMessage = null,
                isError = false
            )
        }
    }

    fun submitRepairRequest(successMessage: String, validationError: String) {
        val state = _repairBooking.value
        if (
            state.fullName.isBlank() ||
            state.phoneNumber.isBlank() ||
            state.phoneBrand.isBlank() ||
            state.phoneModel.isBlank() ||
            state.repairType.isBlank() ||
            state.problem.isBlank()
        ) {
            _repairBooking.update {
                it.copy(statusMessage = validationError, isError = true)
            }
            return
        }

        _repairBooking.value = RepairBookingState(
            statusMessage = successMessage,
            isError = false
        )
    }

    fun dismissRepairMessage() {
        _repairBooking.update { it.copy(statusMessage = null, isError = false) }
    }

    fun login(email: String, password: String, rememberMe: Boolean) {
        if (email.isBlank() || !email.contains("@") || password.isBlank()) {
            _authState.update {
                it.copy(
                    statusMessage = "Please enter a valid email address and password.",
                    isError = true
                )
            }
            return
        }
        val displayName = email.substringBefore("@").replaceFirstChar { it.uppercase() }
        _authState.value = AuthUiState(
            currentUserEmail = email.trim(),
            currentUserName = displayName,
            rememberMe = rememberMe,
            statusMessage = "Signed in as ${email.trim()}",
            isError = false
        )
    }

    fun register(
        fullName: String,
        email: String,
        phone: String,
        password: String,
        confirmPassword: String
    ) {
        when {
            fullName.isBlank() || email.isBlank() || phone.isBlank() -> {
                _authState.update {
                    it.copy(statusMessage = "Please fill in all account details.", isError = true)
                }
            }
            !email.contains("@") -> {
                _authState.update {
                    it.copy(statusMessage = "Please enter a valid email address.", isError = true)
                }
            }
            password.length < 8 -> {
                _authState.update {
                    it.copy(statusMessage = "Password must be at least 8 characters.", isError = true)
                }
            }
            password != confirmPassword -> {
                _authState.update {
                    it.copy(statusMessage = "Passwords do not match.", isError = true)
                }
            }
            else -> {
                _authState.value = AuthUiState(
                    currentUserEmail = email.trim(),
                    currentUserName = fullName.trim(),
                    statusMessage = "Account created for ${fullName.trim()}",
                    isError = false
                )
            }
        }
    }

    fun sendPasswordReset(email: String) {
        if (email.isBlank() || !email.contains("@")) {
            _authState.update {
                it.copy(
                    statusMessage = "Please enter a valid email address.",
                    isError = true,
                    resetLinkSent = false
                )
            }
            return
        }
        _authState.update {
            it.copy(
                statusMessage = "Reset instructions prepared for ${email.trim()}.",
                isError = false,
                resetLinkSent = true
            )
        }
    }

    fun resetPassword(newPassword: String, confirmPassword: String) {
        when {
            newPassword.length < 8 -> {
                _authState.update {
                    it.copy(statusMessage = "New password must be at least 8 characters.", isError = true)
                }
            }
            newPassword != confirmPassword -> {
                _authState.update {
                    it.copy(statusMessage = "Passwords do not match.", isError = true)
                }
            }
            else -> {
                _authState.update {
                    it.copy(
                        statusMessage = "Password updated. You can now login.",
                        isError = false,
                        resetLinkSent = false
                    )
                }
            }
        }
    }

    fun logout() {
        _authState.value = AuthUiState(statusMessage = "Logged out.", isError = false)
    }

    fun clearAuthMessage() {
        _authState.update { it.copy(statusMessage = null, isError = false) }
    }

    companion object {
        fun formatUgx(amount: Long): String {
            return NumberFormat.getNumberInstance(Locale.US).format(amount)
        }
    }
}
