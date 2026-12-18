package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.CartItem
import com.example.ui.theme.BorderHairline
import com.example.ui.theme.DangerRed
import com.example.ui.theme.InkDark
import com.example.ui.theme.InkMuted
import com.example.ui.theme.SurfaceCanvasWhite
import com.example.ui.theme.SurfaceImageGray
import com.example.ui.theme.SurfacePageSoft
import com.example.ui.theme.TealPrimary
import com.example.viewmodel.StoreViewModel

@Composable
fun CartScreen(
    cartItems: List<CartItem>,
    totalItems: Int,
    totalPriceUgx: Long,
    onRemoveFromCart: (String) -> Unit,
    onClearCart: () -> Unit,
    onExploreStore: () -> Unit
) {
    var showCheckoutDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfacePageSoft)
            .padding(horizontal = 20.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 800.dp)
        ) {
            Text(
                text = stringResource(R.string.cart_title),
                style = MaterialTheme.typography.headlineMedium,
                color = InkDark
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = stringResource(R.string.cart_items_count, totalItems),
                style = MaterialTheme.typography.bodyMedium,
                color = InkMuted
            )

            Spacer(modifier = Modifier.height(20.dp))

            if (cartItems.isEmpty()) {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("empty_cart_card"),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = SurfaceCanvasWhite),
                    border = BorderStroke(1.dp, BorderHairline)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp, vertical = 48.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.ShoppingBag,
                            contentDescription = null,
                            tint = TealPrimary,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = stringResource(R.string.cart_empty_title),
                            style = MaterialTheme.typography.headlineSmall,
                            color = InkDark,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = stringResource(R.string.cart_empty_subtitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = InkMuted,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(20.dp))
                        Button(
                            onClick = onExploreStore,
                            colors = ButtonDefaults.buttonColors(containerColor = TealPrimary),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("cart_explore_button")
                        ) {
                            Text(stringResource(R.string.hero_shop_phones))
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(cartItems, key = { it.product.name }) { item ->
                        CartItemCard(
                            item = item,
                            onRemove = { onRemoveFromCart(item.product.name) }
                        )
                    }

                    item(key = "order_summary") {
                        Spacer(modifier = Modifier.height(8.dp))
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("cart_summary_card"),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = SurfaceCanvasWhite),
                            border = BorderStroke(1.dp, BorderHairline)
                        ) {
                            Column(modifier = Modifier.padding(22.dp)) {
                                Text(
                                    text = stringResource(R.string.cart_order_summary),
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = InkDark
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = stringResource(
                                        R.string.cart_total_label,
                                        StoreViewModel.formatUgx(totalPriceUgx)
                                    ),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = TealPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                Button(
                                    onClick = { showCheckoutDialog = true },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(48.dp)
                                        .testTag("proceed_checkout_button"),
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = TealPrimary,
                                        contentColor = Color.White
                                    )
                                ) {
                                    Text(
                                        text = stringResource(R.string.cart_checkout),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showCheckoutDialog) {
        // TODO: Integrate real payment/order submission backend endpoint when available.
        AlertDialog(
            onDismissRequest = { showCheckoutDialog = false },
            title = { Text(stringResource(R.string.cart_checkout_notice_title)) },
            text = {
                Text(
                    stringResource(
                        R.string.cart_checkout_notice_body,
                        StoreViewModel.formatUgx(totalPriceUgx),
                        totalItems
                    )
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showCheckoutDialog = false
                        onClearCart()
                    },
                    modifier = Modifier.testTag("checkout_confirm_ok_button")
                ) {
                    Text(stringResource(R.string.action_ok))
                }
            }
        )
    }
}

@Composable
private fun CartItemCard(
    item: CartItem,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("cart_item_${item.product.id}"),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = SurfaceCanvasWhite),
        border = BorderStroke(1.dp, BorderHairline)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = item.product.imageRes),
                contentDescription = item.product.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(90.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(SurfaceImageGray)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.product.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = InkDark
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "UGX ${StoreViewModel.formatUgx(item.product.priceUgx)}",
                    style = MaterialTheme.typography.bodyLarge,
                    color = TealPrimary,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.cart_quantity_label, item.quantity),
                    style = MaterialTheme.typography.bodyMedium,
                    color = InkMuted
                )
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = onRemove,
                    shape = RoundedCornerShape(6.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DangerRed,
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    modifier = Modifier.testTag("remove_cart_item_${item.product.id}")
                ) {
                    Text(stringResource(R.string.cart_remove))
                }
            }
        }
    }
}
