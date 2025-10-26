package com.egsdevelopment.template.presentation.main

import android.graphics.Color
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import com.egsdevelopment.template.presentation.R
import com.egsdevelopment.template.presentation.composables.app.App
import com.egsdevelopment.template.presentation.designsystem.theme.TemplateTheme
import dagger.hilt.android.AndroidEntryPoint

/**
 * @author e.smits
 * @version 1
 * @since 06-08-2020
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        WindowCompat.setDecorFitsSystemWindows(window, false)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT)
        )
        super.onCreate(savedInstanceState)
        setTheme(R.style.AppTheme)
        setContent {
            TemplateTheme {
                App()
            }
        }
    }
}