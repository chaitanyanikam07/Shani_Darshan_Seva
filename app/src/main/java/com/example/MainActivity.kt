package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.notifications.AartiNotificationScheduler
import com.example.ui.navigation.ShaniGuideApp
import com.example.ui.theme.ShaniShingnapurTheme
import com.example.viewmodel.ShaniGuideViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AartiNotificationScheduler.ensureChannel(this)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setContent {
            val viewModel: ShaniGuideViewModel = viewModel()
            val language by viewModel.language.collectAsStateWithLifecycle()

            ShaniShingnapurTheme(language = language) {
                ShaniGuideApp(viewModel = viewModel)
            }
        }
    }
}
