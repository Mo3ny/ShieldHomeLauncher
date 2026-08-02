package com.shieldhome.launcher

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.*
import com.shieldhome.launcher.data.Preferences
import com.shieldhome.launcher.ui.AppSelectionScreen
import com.shieldhome.launcher.ui.HomeScreen
import com.shieldhome.launcher.ui.theme.ShieldTheme

class MainActivity : ComponentActivity() {

    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        viewModel.init(this)

        setContent {
            ShieldTheme {
                val preferences = remember { Preferences(this) }

                var setupComplete by remember {
                    mutableStateOf(preferences.hasSelectedApps())
                }

                if (!setupComplete) {
                    AppSelectionScreen(
                        viewModel = viewModel,
                        onFinished = {
                            setupComplete = true
                            viewModel.refreshFavorites()
                        }
                    )
                } else {
                    HomeScreen(viewModel)
                }
            }
        }
    }
}
