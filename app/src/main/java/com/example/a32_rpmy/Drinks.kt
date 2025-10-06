@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.a32_rpmy

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter

@Composable
fun DrinksScreen(
    navController: NavController,
    sharedViewModel: SharedViewModel
) {
    val context = LocalContext.current
    val viewModel = remember { DrinksViewModel(context) }
    val drinks = viewModel.drinks

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        if (drinks.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Нет напитков в базе данных", color = MaterialTheme.colorScheme.onBackground)
            }
        } else {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(drinks) { drink ->
                    DrinkItem(
                        navController,
                        drink,
                        sharedViewModel
                    )
                }
            }
        }
    }
}


@Composable
fun DrinkItem(
    navController: NavController,
    drink: Drink,
    sharedViewModel: SharedViewModel
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(0.8f)
            .clickable {
                sharedViewModel.setDrink(drink)
                navController.navigate(SealedScreens.DrinsDescription.route)
            },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = rememberAsyncImagePainter(model = drink.imageUrl),
                contentDescription = drink.name,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )

            // Градиент
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color.Transparent,
                                Color.Transparent,
                                MaterialTheme.colorScheme.surface.copy(alpha = 0.3f),
                                MaterialTheme.colorScheme.surface.copy(alpha = 0.7f),
                                MaterialTheme.colorScheme.surface
                            ),
                            startY = 0.6f,
                            endY = 380f
                        )
                    )
            )

            // Текст
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomStart)
                    .padding(12.dp),
                verticalArrangement = Arrangement.Bottom
            ) {
                Text(
                    text = drink.name,
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = drink.description,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 2
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "${drink.price} руб.",
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
fun DrinkDetails(
    navController: NavController,
    sharedViewModel: SharedViewModel
) {
    val drink = sharedViewModel.selectedDrink
    val isDark = isSystemInDarkTheme()
    val cardBackground = if (isDark) Color(0xFF121212) else MaterialTheme.colorScheme.surface

    if (drink == null) return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1f)
                .clip(RoundedCornerShape(16.dp))
                .background(cardBackground)
        ) {
            Image(
                painter = rememberAsyncImagePainter(drink.imageUrl),
                contentDescription = drink.name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            if (isDark) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xAA121212))
                )
            }
        }

        Text(
            text = drink.name,
            color = MaterialTheme.colorScheme.primary,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = drink.description,
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Text(
            text = "Цена: ${drink.price} руб.",
            color = MaterialTheme.colorScheme.primary,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                navController.popBackStack()
                sharedViewModel.clearDrink()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Назад в меню")
        }
    }
}

val drinksList = listOf(
    Drink(
        id = 1,
        name = "Капучино",
        description = "Эспрессо с молоком и нежной пенкой.",
        imageUrl = "https://images.unsplash.com/photo-1572442388796-11668a67e53d?w=600",
        price = 5.50
    ),
    Drink(
        id = 2,
        name = "Латте",
        description = "Мягкий кофе с молоком, идеален для утра.",
        imageUrl = "https://images.unsplash.com/photo-1541167760496-1628856ab772?w=600",
        price = 5.90
    ),
    Drink(
        id = 3,
        name = "Эспрессо",
        description = "Крепкий бодрящий напиток из 100% арабики.",
        imageUrl = "https://images.unsplash.com/photo-1510626176961-4b37d0f0b52b?w=600",
        price = 4.50
    ),
    Drink(
        id = 4,
        name = "Мокко",
        description = "Кофе с шоколадом и сливками.",
        imageUrl = "https://images.unsplash.com/photo-1561882468-9110e03e0f78?w=600",
        price = 6.20
    ),
    Drink(
        id = 5,
        name = "Матча латте",
        description = "Зелёный чай с молоком и мягким вкусом.",
        imageUrl = "https://images.unsplash.com/photo-1613470208968-9773e9dcd8c7?w=600",
        price = 6.50
    ),
    Drink(
        id = 6,
        name = "Фраппе",
        description = "Холодный кофе со льдом и молочной пеной.",
        imageUrl = "https://images.unsplash.com/photo-1525382455947-f319bc05fb59?w=600",
        price = 6.00
    )
)
