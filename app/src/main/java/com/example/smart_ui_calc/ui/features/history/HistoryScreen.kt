package com.example.smart_ui_calc.ui.features.history

import android.content.res.Configuration
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AddBox
import androidx.compose.material.icons.filled.Autorenew
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smart_ui_calc.ui.theme.GreetingCardTheme
import com.example.smart_ui_calc.ui.theme.RoboFont

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "History",
                        fontFamily = RoboFont,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier.padding(paddingValues)
        ) {
            HistoryItem()
        }

    }
}
//Bottomsheet
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryBottomSheet() {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    ModalBottomSheet(
        onDismissRequest = {},
        sheetState = sheetState,
        shape = RoundedCornerShape(topStart = 25.dp, topEnd = 25.dp),
        containerColor = if (isSystemInDarkTheme()) Color(0xff32343A) else Color(0xff716E7E)
    ) {
        sheetContent()
    }
}

@Composable
fun sheetContent() {
    Column(
        modifier = Modifier.padding(horizontal = 18.dp)
    ) {
        Row(
            modifier = Modifier.padding(bottom = 27.dp , start = 10.dp, end = 10.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "12:40 Aug 25,2025",
                fontSize = 20.sp,
                fontFamily = RoboFont,
                fontWeight = FontWeight.Medium,
            )
            Icon(
                Icons.Default.Close,
                contentDescription = "Close"
            )
        }
        HistoryItem()
        Spacer(modifier = Modifier.padding(10.dp))
        MenuOptionItem("Insert Formula", Icons.Default.AddBox)
        HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp) ,thickness = 1.dp)
        MenuOptionItem("Replace", Icons.Default.Autorenew)
        HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp) ,thickness = 1.dp)
        MenuOptionItem("Copy result", Icons.Default.ContentCopy)
        HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp) ,thickness = 1.dp)
        MenuOptionItem("Delete", Icons.Default.Delete)
    }
}

@Composable
fun MenuOptionItem(
    label: String,
    icon: ImageVector
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 5.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row() {
                Icon(
                    imageVector = icon,
                    modifier = Modifier.size(24.dp),
                    contentDescription = ""
                )
                Text(
                    label,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = RoboFont,
                    modifier = Modifier.padding(10.dp,0.dp,0.dp,0.dp)
                )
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
fun HistoryScreenPreview() {
    GreetingCardTheme {
        HistoryScreen()
    }
}
