package com.example.smart_ui_calc.ui.features.Home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smart_ui_calc.ui.theme.RoboFont

@Composable
fun MenuItem(
    menuItem: MenuItemModel,
    onClick: (String) -> Unit
) {
    Surface(
        modifier = Modifier
            .padding(vertical = 6.dp, horizontal = 16.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(onClick = { onClick(menuItem.route) })
    ) {
        Row(
            modifier = Modifier
                .background(if (isSystemInDarkTheme()) Color(0xff242529) else Color.White)
                .padding(vertical = 17.dp, horizontal = 18.dp)
        ) {
            Icon(
                painter = painterResource(menuItem.icon),
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(24.dp),
                contentDescription = null
            )
            Text(
                menuItem.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                fontFamily = RoboFont,
                modifier = Modifier.padding(18.dp, 0.dp, 0.dp, 0.dp)
            )
        }
    }
}