package com.example.smart_ui_calc.ui.features.basic_caculator

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.smart_ui_calc.R
import com.example.smart_ui_calc.ui.theme.GreetingCardTheme
import com.example.smart_ui_calc.ui.theme.PoppinsFont
import com.example.smart_ui_calc.ui.theme.RoboFont

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BasicCalculatorScreen(
    onBack: () -> Unit
) {
    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = if (isSystemInDarkTheme()) Color(0xff30323E) else Color(0xffF3F5F6)
                ),
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                title = { Text("") },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(
                            painter = painterResource(R.drawable.ai),
                            modifier = Modifier.size(26.dp),
                            contentDescription = null
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column() {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(paddingValues)
                    .clip(RoundedCornerShape(0.dp,0.dp,27.dp,27.dp))
                    .background(if (isSystemInDarkTheme()) Color(0xff30323E) else Color(0xffF3F5F6))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    horizontalAlignment = Alignment.End
                ) {
                    Text(
                        "60x60",
                        fontSize = 55.sp,
                        fontFamily = PoppinsFont,
                        color = if (isSystemInDarkTheme()) Color(0xffBFD3FF) else Color(0xff1E3224)
                    )
                    Text(
                        "1,560", fontSize = 32.sp, fontFamily = RoboFont,
                        color = if (isSystemInDarkTheme()) Color(0xff9BB8CD) else Color(0xff716E7E)
                    )
                    Row(
                        modifier = Modifier
                            .padding(
                                vertical = 17.dp
                            )
                            .fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.swap),
                                modifier = Modifier
                                    .padding(horizontal = 10.dp)
                                    .size(18.dp),
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                contentDescription = null
                            )
                            Text(
                                "Simple",
                                fontSize = 15.sp,
                                fontFamily = RoboFont,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        }
                        VerticalDivider(
                            modifier = Modifier
                                .height(27.dp)
                                .padding(horizontal = 60.dp)
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.history),
                                modifier = Modifier
                                    .padding(horizontal = 10.dp)
                                    .size(18.dp),
                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                contentDescription = null,
                            )
                            Text(
                                "History",
                                fontSize = 15.sp,
                                fontFamily = RoboFont,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                            )
                        }
                    }
                }
            }
            val buttons = SimpleButton.entries.toTypedArray()
            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(buttons){button->
                    SmpButton(button = button){

                    }
                }
            }
        }
    }
}

@Composable
fun SimpleLayout() {

}

@Composable
fun SmpButton(
    button: CalculatorButton,
    onClick: () -> Unit
    ) {
    val backgroundColor = when(button.colorType){
        ButtonType.Action -> Color(0xff0B57D0)
        ButtonType.Number -> if (isSystemInDarkTheme()) Color(0xff22222A) else Color(0xffF3F5F6)
        ButtonType.Special1 -> if(isSystemInDarkTheme()) Color(0xff5D3C57) else Color(0xffE8DBFC)
        ButtonType.Special2 -> MaterialTheme.colorScheme.primaryContainer
    }
    val contentColor = when(button.colorType){
        ButtonType.Action -> Color.White
        ButtonType.Number -> MaterialTheme.colorScheme.onBackground
        ButtonType.Special1 -> if(isSystemInDarkTheme()) Color(0xffFCDAF5) else Color(0xff201635)
        ButtonType.Special2 -> MaterialTheme.colorScheme.onPrimaryContainer
    }
    Box(
        modifier = Modifier
            .padding(5.dp)
            .aspectRatio(1f)
            .size(80.dp)
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable{onClick()},
        contentAlignment = Alignment.Center
    ){
        Text(
            text = button.label,
            fontSize = 30.sp,
            fontFamily = RoboFont,
            color = contentColor,
        )
    }
}
@Composable
fun SciButton(
    button: CalculatorButton,
    onClick: () -> Unit
) {
    val backgroundColor = when(button.colorType){
        ButtonType.Action -> Color(0xff0B57D0)
        ButtonType.Number -> if (isSystemInDarkTheme()) Color(0xff22222A) else Color(0xffF3F5F6)
        ButtonType.Special1 -> if(isSystemInDarkTheme()) Color(0xff5D3C57) else Color(0xffE8DBFC)
        ButtonType.Special2 -> MaterialTheme.colorScheme.primaryContainer
    }
    val contentColor = when(button.colorType){
        ButtonType.Action -> Color.White
        ButtonType.Number -> MaterialTheme.colorScheme.onBackground
        ButtonType.Special1 -> if(isSystemInDarkTheme()) Color(0xffFCDAF5) else Color(0xff201635)
        ButtonType.Special2 -> MaterialTheme.colorScheme.onPrimaryContainer
    }
    Box(
        modifier = Modifier
            .padding(8.dp)
            .size(80.dp, 53.dp)
            .clip(RoundedCornerShape(26.5.dp))
            .background(backgroundColor)
            .clickable{onClick()},
        contentAlignment = Alignment.Center
    ){
        Text(
            text = button.label,
            fontSize = 24.sp,
            fontFamily = RoboFont,
            color = contentColor,
        )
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
    }
}