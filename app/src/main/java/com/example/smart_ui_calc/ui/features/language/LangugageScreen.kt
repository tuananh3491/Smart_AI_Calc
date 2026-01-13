package com.example.smart_ui_calc.ui.features.language

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smart_ui_calc.R
import com.example.smart_ui_calc.data.model.Language
import com.example.smart_ui_calc.ui.theme.GreetingCardTheme
import com.example.smart_ui_calc.ui.theme.RoboFont

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguageScreen(onContinue: () -> Unit) {
    var selectedLanguage by remember { mutableStateOf("en") }
    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Select Language",
                        fontSize = 16.sp,
                        fontFamily = RoboFont,
                        fontWeight = FontWeight.Bold
                    )
                },
                actions = {
                    IconButton(onClick = onContinue) {
                        Icon(Icons.Default.Done, null)
                    }
                }
            )
        }
    ) { paddingValues ->
        val languages = listOf(
            Language("en", stringResource(R.string.english), R.drawable.us),
            Language("zh", stringResource(R.string.chinese), R.drawable.cn),
            Language("hi", "Hindi", R.drawable.`in`),
            Language("fr", "French", R.drawable.fr),
            Language("ar", "Arabic", R.drawable.ae),
            Language("it", "Italian", R.drawable.it),
            Language("es", "Spanish", R.drawable.es),
            Language("bn", "Bengali", R.drawable.bd),
            Language("ru", "Russian", R.drawable.ru),
            Language("pt", "Portuguese", R.drawable.pt)
        )
        LazyColumn (
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            items(languages) { language ->
                LanguageItem(
                    language = language,
                    isSelected = language.code == selectedLanguage,
                    onClick = { selectedLanguage= language.code })
                HorizontalDivider()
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
fun LanguageScreenPreview() {
    GreetingCardTheme {

    }
}