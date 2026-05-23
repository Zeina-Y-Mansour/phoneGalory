package com.example.phoneshow.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.phoneshow.model.Phone
import com.example.phoneshow.ui.theme.*
import com.example.phoneshow.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhoneDetailScreen(phone: Phone, navController: NavController) {
    var addedToCart by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(phone.name, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, null, tint = CardWhite)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor    = PrimaryBlue,
                    titleContentColor = CardWhite
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(padding)
        ) {
            // صورة الموبايل
            AsyncImage(
                model             = phone.imageUrl,
                contentDescription = phone.name,
                contentScale      = ContentScale.Fit,
                modifier          = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
            )

            Column(modifier = Modifier.padding(16.dp)) {
                // الاسم والسعر
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text       = phone.name,
                            fontSize   = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color      = TextDark
                        )
                        Text(
                            text  = phone.brand,
                            color = TextGray,
                            fontSize = 16.sp
                        )
                    }
                    Text(
                        text       = "$${phone.price}",
                        fontSize   = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color      = AccentOrange
                    )
                }

                Spacer(Modifier.height(20.dp))
                Divider()
                Spacer(Modifier.height(16.dp))

                // المواصفات
                Text(
                    text       = stringResource(R.string.specifications),
                    fontSize   = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color      = TextDark
                )
                Spacer(Modifier.height(12.dp))

                SpecRow("الشاشة",      phone.specs.display)
                SpecRow("المعالج",     phone.specs.processor)
                SpecRow("الذاكرة",     phone.specs.ram)
                SpecRow("التخزين",     phone.specs.storage)
                SpecRow("الكاميرا",    phone.specs.camera)
                SpecRow("البطارية",    phone.specs.battery)
                SpecRow("نظام التشغيل", phone.specs.os)

                Spacer(Modifier.height(24.dp))

                // زر الإضافة للسلة
                Button(
                    onClick = { addedToCart = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape  = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (addedToCart) MaterialTheme.colorScheme.secondary
                    else PrimaryBlue
                    )
                ) {
                    Icon(
                        if (addedToCart) Icons.Default.Check
                        else Icons.Default.ShoppingCart,
                        contentDescription = null
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text     = if (addedToCart) "تمت الإضافة ✓"
                                   else stringResource(R.string.add_to_cart),
                        fontSize = 18.sp
                    )
                }
            }
        }
    }
}

// Composable مساعد لعرض سطر مواصفة
@Composable
fun SpecRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = TextGray,   fontWeight = FontWeight.Medium)
        Text(text = value,  color = TextDark,  fontWeight = FontWeight.SemiBold)
    }
    Divider(color = BackgroundGray)
}