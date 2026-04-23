package com.koltfisher.onsitetoolkit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.koltfisher.onsitetoolkit.ui.OnSiteToolkitApp
import com.koltfisher.onsitetoolkit.ui.theme.OnSiteToolkitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            OnSiteToolkitTheme {
                OnSiteToolkitApp()
            }
        }
    }
}