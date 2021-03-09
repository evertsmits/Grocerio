package com.example.blackhawk.app.main

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.blackhawk.R
import dagger.hilt.android.AndroidEntryPoint

/**
 * @author e.smits
 * @version 1
 * @since 06-08-2020
 */
@AndroidEntryPoint
class MainActivity : AppCompatActivity(R.layout.activity_main) {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.AppTheme)
    }
}