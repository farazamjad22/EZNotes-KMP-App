package com.eznotes

import androidx.compose.ui.window.ComposeUIViewController
import com.eznotes.di.appModules
import org.koin.core.context.startKoin

fun MainViewController() = ComposeUIViewController(
    configure = {
        startKoin {
            modules(appModules(getDatabaseBuilder()))
        }
    }
) {
    App()
}
