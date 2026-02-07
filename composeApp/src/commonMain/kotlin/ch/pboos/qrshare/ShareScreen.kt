package ch.pboos.qrshare

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.unit.dp
import io.github.alexzhirkevich.qrose.options.*
import io.github.alexzhirkevich.qrose.rememberQrCodePainter

@Composable
fun ShareScreen(sharedText: String) {
    val parsed = remember(sharedText) { TextParser.parse(sharedText) }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                // Top half - QR Code (if URL exists)
                if (parsed.url != null) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            val qrCodePainter = rememberQrCodePainter(parsed.url) {
                                shapes {
                                    ball = QrBallShape.roundCorners(.2f)
                                    darkPixel = QrPixelShape.roundCorners(.2f)
                                    frame = QrFrameShape.roundCorners(0.2f)
                                }
                            }

                            Image(
                                painter = qrCodePainter,
                                contentDescription = "QR Code for ${parsed.url}",
                                modifier = Modifier
                                    .size(300.dp)
                                    .padding(16.dp)
                            )
                        }
                    }
                }

                // Bottom half - Text display
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                    ) {
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .padding(16.dp)
                        ) {
                            if (parsed.remainingText.isNotEmpty()) {
                                Text(
                                    text = parsed.remainingText,
                                    style = MaterialTheme.typography.bodyLarge,
                                    modifier = Modifier.verticalScroll(rememberScrollState())
                                )
                            } else {
                                Text(
                                    text = "No additional text",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        if (parsed.url != null) {
                            Text(
                                text = parsed.url,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
