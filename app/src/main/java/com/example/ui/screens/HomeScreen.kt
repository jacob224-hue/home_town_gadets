package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.VolumeUp
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.BatteryChargingFull
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.KeyboardArrowDown
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.PhoneAndroid
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.CategoryActionType
import com.example.model.CategoryItem
import com.example.model.PriceRangeFilter
import com.example.model.Product
import com.example.model.RepairIconKind
import com.example.model.RepairServiceItem
import com.example.model.SortOption
import com.example.ui.theme.BorderHairline
import com.example.ui.theme.HeartRed
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.InkSubtle
import com.example.ui.theme.StarAmber
import com.example.ui.theme.SurfaceCanvasWhite
import com.example.ui.theme.SurfaceImageGray
import com.example.ui.theme.SurfacePageSoft
import com.example.ui.theme.SwatchBlack
import com.example.ui.theme.SwatchBlue
import com.example.ui.theme.SwatchSilver
import com.example.ui.theme.TealMintTint
import com.example.ui.theme.TealPrimary
import com.example.viewmodel.StoreViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    listState: LazyListState,
    categories: List<CategoryItem>,
    availableColors: List<String>,
    products: List<Product>,
    repairServices: List<RepairServiceItem>,
    selectedFilter: String?,
    selectedPriceRange: PriceRangeFilter?,
    selectedColor: String?,
    minRating: Float?,
    sortOption: SortOption,
    wishlistIds: Set<String>,
    searchQuery: String,
    onCategoryClick: (CategoryItem) -> Unit,
    onPriceRangeClick: (PriceRangeFilter) -> Unit,
    onColorClick: (String) -> Unit,
    onRatingClick: (Float) -> Unit,
    onSortOptionSelect: (SortOption) -> Unit,
    onClearAllFilters: () -> Unit,
    onToggleWishlist: (String) -> Unit,
    onAddToCart: (Product) -> Unit,
    onRepairPhoneClick: () -> Unit,
    onRequestRepairService: (RepairServiceItem) -> Unit
) {
    var showFilterSheet by remember { mutableStateOf(false) }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceCanvasWhite)
    ) {
        val showSidebar = maxWidth >= 720.dp

        Row(modifier = Modifier.fillMaxSize()) {
            if (showSidebar) {
                Surface(
                    modifier = Modifier
                        .width(248.dp)
                        .padding(start = 16.dp, top = 16.dp, bottom = 16.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = SurfaceCanvasWhite,
                    border = BorderStroke(1.dp, BorderHairline)
                ) {
                    FilterPanelContent(
                        categories = categories,
                        availableColors = availableColors,
                        selectedFilter = selectedFilter,
                        selectedPriceRange = selectedPriceRange,
                        selectedColor = selectedColor,
                        minRating = minRating,
                        onCategoryClick = onCategoryClick,
                        onPriceRangeClick = onPriceRangeClick,
                        onColorClick = onColorClick,
                        onRatingClick = onRatingClick,
                        onClearAllFilters = onClearAllFilters,
                        modifier = Modifier
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp)
                    )
                }
            }

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                item(key = "catalog_header") {
                    CatalogHeaderBar(
                        productCount = products.size,
                        activeLabel = selectedFilter ?: if (searchQuery.isNotBlank()) searchQuery else stringResource(R.string.all_products_label),
                        selectedFilter = selectedFilter,
                        selectedPriceRange = selectedPriceRange,
                        selectedColor = selectedColor,
                        minRating = minRating,
                        sortOption = sortOption,
                        showMobileFilterButton = !showSidebar,
                        onOpenFilters = { showFilterSheet = true },
                        onSortOptionSelect = onSortOptionSelect,
                        onRemoveCategory = {
                            val cat = categories.find { it.name == selectedFilter }
                            if (cat != null) onCategoryClick(cat) else onClearAllFilters()
                        },
                        onRemovePrice = { selectedPriceRange?.let(onPriceRangeClick) },
                        onRemoveColor = { selectedColor?.let(onColorClick) },
                        onRemoveRating = { minRating?.let(onRatingClick) },
                        onClearAllFilters = onClearAllFilters
                    )
                }

                item(key = "products_grid") {
                    ProductsGridSection(
                        products = products,
                        wishlistIds = wishlistIds,
                        onToggleWishlist = onToggleWishlist,
                        onAddToCart = onAddToCart,
                        onClearAllFilters = onClearAllFilters
                    )
                }

                item(key = "store_promo_and_repairs") {
                    RepairServicesBannerAndGrid(
                        services = repairServices,
                        onRepairPhoneClick = onRepairPhoneClick,
                        onRequestRepair = onRequestRepairService
                    )
                }
            }
        }
    }

    if (showFilterSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showFilterSheet = false },
            sheetState = sheetState,
            containerColor = SurfaceCanvasWhite
        ) {
            FilterPanelContent(
                categories = categories,
                availableColors = availableColors,
                selectedFilter = selectedFilter,
                selectedPriceRange = selectedPriceRange,
                selectedColor = selectedColor,
                minRating = minRating,
                onCategoryClick = {
                    onCategoryClick(it)
                    if (it.actionType == CategoryActionType.OPEN_REPAIRS) {
                        showFilterSheet = false
                    }
                },
                onPriceRangeClick = onPriceRangeClick,
                onColorClick = onColorClick,
                onRatingClick = onRatingClick,
                onClearAllFilters = onClearAllFilters,
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(start = 20.dp, end = 20.dp, bottom = 28.dp)
            )
        }
    }
}

@Composable
private fun CatalogHeaderBar(
    productCount: Int,
    activeLabel: String,
    selectedFilter: String?,
    selectedPriceRange: PriceRangeFilter?,
    selectedColor: String?,
    minRating: Float?,
    sortOption: SortOption,
    showMobileFilterButton: Boolean,
    onOpenFilters: () -> Unit,
    onSortOptionSelect: (SortOption) -> Unit,
    onRemoveCategory: () -> Unit,
    onRemovePrice: () -> Unit,
    onRemoveColor: () -> Unit,
    onRemoveRating: () -> Unit,
    onClearAllFilters: () -> Unit
) {
    var sortMenuOpen by remember { mutableStateOf(false) }
    val hasActiveChips = selectedFilter != null || selectedPriceRange != null || selectedColor != null || minRating != null

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.featured_title),
                    style = MaterialTheme.typography.headlineSmall,
                    color = InkDark,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(color = InkMuted)) {
                            append("Showing $productCount Products for ")
                        }
                        withStyle(SpanStyle(color = TealPrimary, fontWeight = FontWeight.SemiBold)) {
                            append("\"$activeLabel\"")
                        }
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 13.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (showMobileFilterButton) {
                    OutlinedButton(
                        onClick = onOpenFilters,
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, BorderHairline),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("open_filters_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Tune,
                            contentDescription = stringResource(R.string.cd_filters),
                            tint = InkDark,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.filters_title),
                            color = InkDark,
                            fontSize = 13.sp
                        )
                    }
                }

                Box {
                    OutlinedButton(
                        onClick = { sortMenuOpen = true },
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(1.dp, BorderHairline),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("sort_by_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = null,
                            tint = StarAmber,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = sortOption.label,
                            color = InkDark,
                            fontSize = 13.sp,
                            maxLines = 1
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Outlined.KeyboardArrowDown,
                            contentDescription = null,
                            tint = InkMuted,
                            modifier = Modifier.size(16.dp)
                        )
                    }

                    DropdownMenu(
                        expanded = sortMenuOpen,
                        onDismissRequest = { sortMenuOpen = false },
                        modifier = Modifier.background(SurfaceCanvasWhite)
                    ) {
                        SortOption.entries.forEach { option ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        text = option.label,
                                        color = if (option == sortOption) TealPrimary else InkDark,
                                        fontWeight = if (option == sortOption) FontWeight.SemiBold else FontWeight.Normal
                                    )
                                },
                                onClick = {
                                    onSortOptionSelect(option)
                                    sortMenuOpen = false
                                }
                            )
                        }
                    }
                }
            }
        }

        if (hasActiveChips) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                selectedFilter?.let {
                    ActiveFilterTagChip(label = "Category: $it", onRemove = onRemoveCategory)
                }
                selectedPriceRange?.let {
                    ActiveFilterTagChip(label = it.label, onRemove = onRemovePrice)
                }
                selectedColor?.let {
                    ActiveFilterTagChip(label = "Color: $it", onRemove = onRemoveColor)
                }
                minRating?.let {
                    ActiveFilterTagChip(label = "Rating: > ${it.toInt()}★", onRemove = onRemoveRating)
                }
                TextButton(
                    onClick = onClearAllFilters,
                    modifier = Modifier.testTag("header_clear_all_button")
                ) {
                    Text(
                        text = stringResource(R.string.clear_all),
                        color = TealPrimary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
private fun ActiveFilterTagChip(
    label: String,
    onRemove: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = TealMintTint,
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onRemove)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = label,
                color = InkDark,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
            Icon(
                imageVector = Icons.Outlined.Close,
                contentDescription = stringResource(R.string.clear_all),
                tint = TealPrimary,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}

@Composable
private fun FilterPanelContent(
    categories: List<CategoryItem>,
    availableColors: List<String>,
    selectedFilter: String?,
    selectedPriceRange: PriceRangeFilter?,
    selectedColor: String?,
    minRating: Float?,
    onCategoryClick: (CategoryItem) -> Unit,
    onPriceRangeClick: (PriceRangeFilter) -> Unit,
    onColorClick: (String) -> Unit,
    onRatingClick: (Float) -> Unit,
    onClearAllFilters: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Outlined.Tune,
                    contentDescription = null,
                    tint = InkDark,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.filters_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = InkDark
                )
            }
            TextButton(
                onClick = onClearAllFilters,
                modifier = Modifier.testTag("sidebar_clear_all_button")
            ) {
                Text(
                    text = stringResource(R.string.clear_all),
                    color = TealPrimary,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        HorizontalDivider(color = BorderHairline)

        // Category checkboxes
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = stringResource(R.string.filter_category),
                style = MaterialTheme.typography.labelLarge,
                color = InkDark
            )
            Spacer(modifier = Modifier.height(4.dp))
            categories.forEach { category ->
                val isChecked = selectedFilter == category.name
                FilterCheckboxRow(
                    label = category.name,
                    checked = isChecked,
                    onClick = { onCategoryClick(category) },
                    testTag = "category_card_${category.name.lowercase().replace(" ", "_")}"
                )
            }
        }

        HorizontalDivider(color = BorderHairline)

        // Price checkboxes
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = stringResource(R.string.filter_price),
                style = MaterialTheme.typography.labelLarge,
                color = InkDark
            )
            Spacer(modifier = Modifier.height(4.dp))
            PriceRangeFilter.entries.forEach { range ->
                FilterCheckboxRow(
                    label = range.label,
                    checked = selectedPriceRange == range,
                    onClick = { onPriceRangeClick(range) },
                    testTag = "price_filter_${range.name.lowercase()}"
                )
            }
        }

        HorizontalDivider(color = BorderHairline)

        // Color pill chips
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = stringResource(R.string.filter_color),
                style = MaterialTheme.typography.labelLarge,
                color = InkDark
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                availableColors.forEach { colorName ->
                    val isSelected = selectedColor == colorName
                    val dotColor = when (colorName) {
                        "Black" -> SwatchBlack
                        "Blue" -> SwatchBlue
                        else -> SwatchSilver
                    }
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) TealMintTint else SurfaceCanvasWhite,
                        border = BorderStroke(1.dp, if (isSelected) TealPrimary else BorderHairline),
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { onColorClick(colorName) }
                            .testTag("color_chip_${colorName.lowercase()}")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .clip(CircleShape)
                                    .background(dotColor)
                            )
                            Text(
                                text = colorName,
                                fontSize = 12.sp,
                                color = InkDark,
                                fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
                            )
                        }
                    }
                }
            }
        }

        HorizontalDivider(color = BorderHairline)

        // Rating chips
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = stringResource(R.string.filter_rating),
                style = MaterialTheme.typography.labelLarge,
                color = InkDark
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(4.9f to "5", 4.5f to ">4", 3.5f to ">3").forEach { (floor, label) ->
                    val isSelected = minRating == floor
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) TealMintTint else SurfaceCanvasWhite,
                        border = BorderStroke(1.dp, if (isSelected) TealPrimary else BorderHairline),
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { onRatingClick(floor) }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = label,
                                fontSize = 12.sp,
                                color = InkDark,
                                fontWeight = FontWeight.Medium
                            )
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                tint = StarAmber,
                                modifier = Modifier.size(13.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FilterCheckboxRow(
    label: String,
    checked: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(48.dp)
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 4.dp)
            .testTag(testTag),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Box(
            modifier = Modifier
                .size(20.dp)
                .clip(RoundedCornerShape(5.dp))
                .background(if (checked) TealPrimary else SurfaceCanvasWhite)
                .border(
                    width = 1.5.dp,
                    color = if (checked) TealPrimary else BorderHairline,
                    shape = RoundedCornerShape(5.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            if (checked) {
                Icon(
                    imageVector = Icons.Outlined.Check,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(14.dp)
                )
            }
        }
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = if (checked) InkDark else InkMuted,
            fontWeight = if (checked) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}

@Composable
private fun ProductsGridSection(
    products: List<Product>,
    wishlistIds: Set<String>,
    onToggleWishlist: (String) -> Unit,
    onAddToCart: (Product) -> Unit,
    onClearAllFilters: () -> Unit
) {
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        if (products.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = SurfacePageSoft),
                border = BorderStroke(1.dp, BorderHairline)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = stringResource(R.string.no_matching_products),
                        style = MaterialTheme.typography.bodyLarge,
                        color = InkMuted
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = onClearAllFilters,
                        colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("empty_clear_filter_button")
                    ) {
                        Text(stringResource(R.string.clear_filter))
                    }
                }
            }
        } else {
            val columns = when {
                maxWidth >= 920.dp -> 4
                maxWidth >= 520.dp -> 2
                else -> 1
            }
            val rows = products.chunked(columns)
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                rows.forEach { rowProducts ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        rowProducts.forEach { product ->
                            MarketplaceProductCard(
                                product = product,
                                isWishlisted = product.id in wishlistIds,
                                onToggleWishlist = { onToggleWishlist(product.id) },
                                onAddToCart = { onAddToCart(product) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        repeat(columns - rowProducts.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MarketplaceProductCard(
    product: Product,
    isWishlisted: Boolean,
    onToggleWishlist: () -> Unit,
    onAddToCart: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.testTag("product_card_${product.id}"),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceCanvasWhite),
        border = BorderStroke(1.dp, BorderHairline)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(165.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(SurfaceImageGray),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = product.imageRes),
                    contentDescription = product.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontSize = 15.sp,
                    color = InkDark,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                IconButton(
                    onClick = onToggleWishlist,
                    modifier = Modifier.testTag("wishlist_${product.id}")
                ) {
                    Icon(
                        imageVector = if (isWishlisted) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = stringResource(R.string.cd_wishlist),
                        tint = if (isWishlisted) HeartRed else InkSubtle,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                repeat(5) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = StarAmber,
                        modifier = Modifier.size(13.dp)
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stringResource(R.string.reviews_suffix, product.reviewCountLabel),
                    fontSize = 11.sp,
                    color = InkMuted
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.LocationOn,
                    contentDescription = null,
                    tint = InkSubtle,
                    modifier = Modifier.size(13.dp)
                )
                Text(
                    text = "${product.location} • ${product.category}",
                    fontSize = 11.sp,
                    color = InkMuted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "UGX ${StoreViewModel.formatUgx(product.priceUgx)}",
                    style = MaterialTheme.typography.titleMedium,
                    color = InkDark,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = stringResource(R.string.sold_suffix, product.soldCountLabel),
                    fontSize = 11.sp,
                    color = InkMuted
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = onAddToCart,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("add_to_cart_${product.id}"),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = TealPrimary,
                    contentColor = Color.White
                )
            ) {
                Icon(
                    imageVector = Icons.Outlined.ShoppingBag,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.add_to_cart),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Composable
private fun RepairServicesBannerAndGrid(
    services: List<RepairServiceItem>,
    onRepairPhoneClick: () -> Unit,
    onRequestRepair: (RepairServiceItem) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            color = TealMintTint,
            border = BorderStroke(1.dp, BorderHairline)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.repairs_eyebrow),
                        style = MaterialTheme.typography.labelSmall,
                        color = TealPrimary
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.repairs_title),
                        style = MaterialTheme.typography.titleLarge,
                        color = InkDark
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.repairs_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = InkMuted
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Button(
                    onClick = onRepairPhoneClick,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("hero_repair_phone_button")
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Build,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(stringResource(R.string.hero_repair_phone))
                }
            }
        }

        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val columns = when {
                maxWidth >= 820.dp -> 3
                maxWidth >= 520.dp -> 2
                else -> 1
            }
            val rows = services.chunked(columns)
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                rows.forEach { rowServices ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowServices.forEach { service ->
                            val icon = when (service.iconKind) {
                                RepairIconKind.SCREEN -> Icons.Outlined.PhoneAndroid
                                RepairIconKind.BATTERY -> Icons.Outlined.BatteryChargingFull
                                RepairIconKind.CAMERA -> Icons.Outlined.CameraAlt
                                RepairIconKind.SPEAKER -> Icons.AutoMirrored.Outlined.VolumeUp
                                RepairIconKind.CHARGING_PORT -> Icons.Outlined.Build
                                RepairIconKind.WATER_DAMAGE -> Icons.Outlined.WaterDrop
                            }
                            Card(
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("repair_service_${service.name.lowercase().replace(" ", "_")}"),
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = SurfaceCanvasWhite),
                                border = BorderStroke(1.dp, BorderHairline)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Box(
                                        modifier = Modifier
                                            .size(42.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(TealMintTint),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = icon,
                                            contentDescription = service.name,
                                            tint = TealPrimary,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = service.name,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontSize = 15.sp,
                                        color = InkDark
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = service.description,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontSize = 13.sp,
                                        color = InkMuted
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    TextButton(
                                        onClick = { onRequestRepair(service) },
                                        contentPadding = PaddingValues(0.dp),
                                        modifier = Modifier.testTag("request_repair_${service.name.lowercase().replace(" ", "_")}")
                                    ) {
                                        Text(
                                            text = stringResource(R.string.request_repair_arrow),
                                            color = TealPrimary,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                        }
                        repeat(columns - rowServices.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}
