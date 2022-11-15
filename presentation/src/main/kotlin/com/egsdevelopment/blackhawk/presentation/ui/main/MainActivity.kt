package com.egsdevelopment.blackhawk.presentation.ui.main

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import com.egsdevelopment.blackhawk.presentation.ui.app.App
import com.egsdevelopment.presentation.R
import dagger.hilt.android.AndroidEntryPoint

/**
 * @author e.smits
 * @version 1
 * @since 06-08-2020
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.AppTheme)
        setContent {
            App()
        }
    }
}