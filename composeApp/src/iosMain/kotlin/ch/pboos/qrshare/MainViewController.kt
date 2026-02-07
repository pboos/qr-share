package ch.pboos.qrshare

import androidx.compose.ui.window.ComposeUIViewController

fun MainViewController() = ComposeUIViewController { App() }

fun setSharedText(text: String) {
    ShareState.sharedText.value = text
}