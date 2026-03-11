package com.bhuvaneshw.volumeshortcut.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.bhuvaneshw.volumeshortcut.R
import com.bhuvaneshw.volumeshortcut.manager.VolumeBarManager
import com.bhuvaneshw.volumeshortcut.ui.theme.VolumeShortcutsTheme

class MainActivity : ComponentActivity() {
    private lateinit var volumeBarManager: VolumeBarManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        volumeBarManager = VolumeBarManager(this)

        setContent {
            VolumeShortcutsTheme {
                MainScreen(volumeBarManager)
            }
        }
    }
}

@Composable
private fun MainScreen(volumeBarManager: VolumeBarManager) {
    Scaffold(
        topBar = appBar(),
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            ShowVolumeBarSection(
                volumeBarManager = volumeBarManager,
                modifier = Modifier.weight(1f)
            )

            LinkSection()
        }
    }
}

@Composable
private fun ShowVolumeBarSection(volumeBarManager: VolumeBarManager, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Button(
            onClick = {
                volumeBarManager.showVolumeBar()
            }
        ) {
            Text(text = "Show Volume Bar")
        }
    }
}

@Composable
private fun ColumnScope.LinkSection(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val link = "https://github.com/Bhuvaneshw"

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(4.dp)
            .clip(RoundedCornerShape(12.dp))
            .align(Alignment.CenterHorizontally)
            .clickable {
                context.startActivity(Intent(Intent.ACTION_VIEW, link.toUri()))
            }
            .padding(6.dp)
    ) {
        Text(text = "By Bhuvaneshwaran")
        Text(link, color = MaterialTheme.colorScheme.primary)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
private fun appBar(): @Composable () -> Unit = {
    TopAppBar(
        title = { Text(text = stringResource(R.string.app_name)) }
    )
}
