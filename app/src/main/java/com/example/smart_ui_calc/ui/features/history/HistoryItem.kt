package com.example.smart_ui_calc.ui.features.history

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smart_ui_calc.ui.theme.RoboFont

@Composable
fun HistoryItem(
) {
    Surface(
        modifier = Modifier
            .padding(vertical = 6.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(width = 1.dp, color = if (isSystemInDarkTheme()) Color(0xff32343A) else Color(0xff716E7E)),
    ) {
        Row(
            modifier = Modifier
                .background(if (isSystemInDarkTheme()) Color(0xff242529) else Color.White)
                .padding(vertical = 17.dp, horizontal = 18.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column() {
                Text(
                    "901 × √34",
                    fontFamily = RoboFont,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    color = if (isSystemInDarkTheme()) Color(0xff9BB8CD) else Color(0xff716E7E)
                )
                Text(
                    "5,253.68766",
                    fontFamily = RoboFont,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Medium,
                )
            }
            Icon(
                Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = "Get Detail",
                tint = if (isSystemInDarkTheme()) Color(0xff32343A) else Color(0xff716E7E)
            )
        }
    }
}
