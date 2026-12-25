package com.matmajha.cinematicstudio

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.compose.ui.viewinterop.AndroidView

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { StudioHome() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudioHome() {
    var selectedVideo by remember { mutableStateOf<Uri?>(null) }
    var status by remember { mutableStateOf("तुमचा व्हिडिओ निवडून पहिला प्रोजेक्ट सुरू करा.") }
    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            selectedVideo = uri
            status = "व्हिडिओ निवडला आहे. पुढील टप्प्यात Scene Analysis जोडले जाईल."
        }
    }

    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(title = {
                    Column {
                        Text("MAT MAJHA")
                        Text("AI CINEMATIC STUDIO", style = MaterialTheme.typography.labelSmall)
                    }
                })
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(18.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text("तुझा Cinematic Video Editor", style = MaterialTheme.typography.headlineSmall)
                Text("AI-assisted editing • Emotion-aware SFX • MP4 workflow")
                Button(
                    onClick = { picker.launch(arrayOf("video/*")) },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("व्हिडिओ निवडा") }

                selectedVideo?.let { uri ->
                    Text("निवडलेला व्हिडिओ", style = MaterialTheme.typography.titleMedium)
                    val context = androidx.compose.ui.platform.LocalContext.current
                    val player = remember(uri) {
                        ExoPlayer.Builder(context).build().apply {
                            setMediaItem(MediaItem.fromUri(uri))
                            prepare()
                            playWhenReady = false
                        }
                    }
                    DisposableEffect(player) { onDispose { player.release() } }
                    AndroidView(
                        factory = { ctx -> PlayerView(ctx).apply { this.player = player } },
                        modifier = Modifier.fillMaxWidth().height(220.dp)
                    )
                }

                Text(status, style = MaterialTheme.typography.bodyMedium)
                HorizontalDivider()
                FeatureRow("Scene Detection", "पुढील टप्प्यात जोडले जाईल")
                FeatureRow("Emotion + Adaptive SFX", "भावनेनुसार Music आणि SFX")
                FeatureRow("Cinematic Colour & Motion", "पुढील टप्प्यात जोडले जाईल")
                FeatureRow("MP4 Export", "Rendering Engine पुढील टप्प्यात जोडले जाईल")
                Text(
                    "टीप: ही पहिली Android app foundation आहे. AI analysis, automatic editing आणि export अजून implement केलेले नाहीत.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
fun FeatureRow(title: String, detail: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(detail, style = MaterialTheme.typography.bodySmall)
        }
    }
}
