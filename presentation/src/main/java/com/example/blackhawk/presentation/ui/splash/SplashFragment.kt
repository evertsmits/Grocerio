package com.example.blackhawk.presentation.ui.splash

import android.os.Bundle
import android.os.Handler
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.presentation.R
import dagger.hilt.android.AndroidEntryPoint

/**
 * @author e.smits
 * @version 1
 * @since 19-02-2021
 */

@AndroidEntryPoint
class SplashFragment : Fragment(R.layout.fragment_splash) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        showSplashAndNavigateToHome()
    }

    private fun showSplashAndNavigateToHome() {
        Handler().postDelayed({
            findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToHomeFragment())
        }, 2500)
    }
}