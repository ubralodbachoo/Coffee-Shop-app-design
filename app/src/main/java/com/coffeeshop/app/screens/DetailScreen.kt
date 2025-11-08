package com.coffeeshop.app.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.coffeeshop.app.ui.theme.CoffeeBrown
import com.coffeeshop.app.ui.theme.CoffeeShopTheme
import com.coffeeshop.app.ui.theme.Gray
import com.coffeeshop.app.ui.theme.LightGray
import com.coffeeshop.app.ui.theme.StarYellow

/**
 * Detail Screen - მესამე გვერდი
 * აჩვენებს პროდუქტის დეტალურ ინფორმაციას
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    onBackClick: () -> Unit = {}
) {
    var isFavorite by remember { mutableStateOf(false) }
    var selectedSize by remember { mutableStateOf("M") }
    var isDescriptionExpanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            // ზედა Navigation Bar
            TopAppBar(
                title = {
                    Text(
                        text = "Detail",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { isFavorite = !isFavorite }) {
                        Icon(
                            imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = "Favorite",
                            tint = if (isFavorite) Color.Red else Color.Black
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.White)
        ) {
            // პროდუქტის სურათი
            AsyncImage(
                model = "https://images.unsplash.com/photo-1572442388796-11668a67e53d?w=800",
                contentDescription = "Coffee product",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .padding(16.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
            ) {
                // პროდუქტის სახელი
                Text(
                    text = "Caffe Mocha",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Iced/Hot ინდიკატორი
                Text(
                    text = "Iced/Hot",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Normal,
                    color = Gray
                )

                Spacer(modifier = Modifier.height(12.dp))

                // რეიტინგი და Icon-ები
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // რეიტინგი
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocalCafe,
                            contentDescription = null,
                            tint = StarYellow,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "4.8",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "(530)",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Normal,
                            color = Gray
                        )
                    }

                    // მახასიათებლების Icon-ები
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        CoffeeFeatureIcon(Icons.Default.LocalCafe)
                        CoffeeFeatureIcon(Icons.Default.WaterDrop)
                        CoffeeFeatureIcon(Icons.Default.LocalFireDepartment)
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                Divider(color = LightGray, thickness = 1.dp)

                Spacer(modifier = Modifier.height(16.dp))

                // აღწერა
                Text(
                    text = "Description",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(8.dp))

                val descriptionText = "A cappuccino is an approximately 150 ml (5 oz) beverage, with 25 ml of espresso coffee and 85ml of fresh milk the fo..."

                Text(
                    text = descriptionText,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Gray,
                    lineHeight = 20.sp,
                    maxLines = if (isDescriptionExpanded) Int.MAX_VALUE else 3,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                // "Read More" ტექსტი
                Text(
                    text = "Read More",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = CoffeeBrown,
                    modifier = Modifier.clickable { isDescriptionExpanded = !isDescriptionExpanded }
                )

                Spacer(modifier = Modifier.height(20.dp))

                // ზომის არჩევა
                Text(
                    text = "Size",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SizeButton(
                        size = "S",
                        isSelected = selectedSize == "S",
                        onClick = { selectedSize = "S" },
                        modifier = Modifier.weight(1f)
                    )
                    SizeButton(
                        size = "M",
                        isSelected = selectedSize == "M",
                        onClick = { selectedSize = "M" },
                        modifier = Modifier.weight(1f)
                    )
                    SizeButton(
                        size = "L",
                        isSelected = selectedSize == "L",
                        onClick = { selectedSize = "L" },
                        modifier = Modifier.weight(1f)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // ფასი და "Buy Now" ღილაკი
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // ფასი
                    Column {
                        Text(
                            text = "Price",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Normal,
                            color = Gray
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "$ 4.53",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = CoffeeBrown
                        )
                    }

                    // "Buy Now" ღილაკი
                    Button(
                        onClick = { /* Buy action */ },
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 16.dp)
                            .height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CoffeeBrown
                        )
                    ) {
                        Text(
                            text = "Buy Now",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

/**
 * ზომის არჩევის ღილაკი
 */
@Composable
fun SizeButton(
    size: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(48.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) LightGray else Color.White)
            .border(
                width = 1.dp,
                color = if (isSelected) CoffeeBrown else LightGray,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = size,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = if (isSelected) CoffeeBrown else Color.Black
        )
    }
}

/**
 * ყავის მახასიათებლების Icon
 */
@Composable
fun CoffeeFeatureIcon(icon: ImageVector) {
    Box(
        modifier = Modifier
            .size(44.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(LightGray),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = CoffeeBrown,
            modifier = Modifier.size(20.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DetailScreenPreview() {
    CoffeeShopTheme {
        DetailScreen()
    }
}

