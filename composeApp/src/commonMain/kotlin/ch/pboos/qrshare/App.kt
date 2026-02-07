package ch.pboos.qrshare

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

// Global state for shared text
object ShareState {
    var sharedText = mutableStateOf<String?>(null)
}

@Composable
@Preview
fun App() {
    val sharedText by ShareState.sharedText
    
    MaterialTheme {
        if (sharedText != null) {
            ShareScreen(sharedText!!)
        } else {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Waiting for shared text...")
            }
        }
    }
}