package com.salle.aaguilerafoodapp

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.salle.aaguilerafoodapp.screens.HomeScreen
import com.salle.aaguilerafoodapp.ui.theme.AAguileraFoodAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                Color.TRANSPARENT, // Scrim color for light status bar
                Color.TRANSPARENT  // Scrim color for dark status bar (not used in this case)
            )
        )
        super.onCreate(savedInstanceState)
        setContent {
            AAguileraFoodAppTheme {
                HomeScreen()
            }
        }
    }
}
