package com.example.smart_ui_calc.ui.features.Home

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smart_ui_calc.R
import com.example.smart_ui_calc.navigation.Screen
import com.example.smart_ui_calc.ui.theme.GreetingCardTheme
import com.example.smart_ui_calc.ui.theme.RoboFont

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onMenuClick: (String) -> Unit) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        topBar = {
            TopAppBar(
                modifier = Modifier.padding(horizontal = 5.dp),
                title = {
                    Text(
                        "Ai Calculator",
                        fontSize = 18.sp,
                        fontFamily = RoboFont,
                        fontWeight = FontWeight.Medium
                    )
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Settings, null)
                    }
                }
            )
        }
    ) { paddingValues ->
        val menuItems = listOf<MenuItemModel>(
            MenuItemModel("Basic Calculator", R.drawable.basic, Screen.BasicCalculator.route),
            MenuItemModel("AI Calculator", R.drawable.ai, ""),
            MenuItemModel("Unit Converter", R.drawable.unit, ""),
            MenuItemModel("Currency Converter", R.drawable.currency, ""),
            MenuItemModel("Discount Calculator", R.drawable.discount, ""),
            MenuItemModel("Tip Calculator", R.drawable.tip, ""),
            MenuItemModel("Date Calculator", R.drawable.date, ""),
            MenuItemModel("Loan Calculator", R.drawable.loan, ""),
            MenuItemModel("GPA Calculator", R.drawable.gpa, ""),
            MenuItemModel("BMI Calculator", R.drawable.bmi, ""),
            )
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
        ) {
            items(menuItems) { item ->
                MenuItem(item, onMenuClick)
            }
        }

    }
}

@Preview(
    name = "Light Mode",
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    showBackground = true
)
@Preview(
    name = "Dark Mode",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
@Composable
fun SplashScreenPreview() {
    GreetingCardTheme {
//        HomeScreen()
    }
}