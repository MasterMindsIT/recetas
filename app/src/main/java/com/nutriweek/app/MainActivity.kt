package com.nutriweek.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.nutriweek.app.app.navigation.AppNavHost
import com.nutriweek.app.core.designsystem.NutriTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NutriTheme {
                AppNavHost()
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NutriTheme {
        AppNavHost()
    }
}