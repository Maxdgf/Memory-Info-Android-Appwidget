package com.maxdgf.meminfo


import android.os.Bundle

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

import com.maxdgf.meminfo.ui.theme.MemInfoTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MemInfoTheme {
                DefaultScreen()
            }
        }
    }
}

@Composable
private fun DefaultScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = """
                Long-press on the home screen, 
                tap the "Widgets" button, 
                then find and add the "Mem Info" widget.
            """.trimIndent()
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun DefaultScreenPreview() {
    DefaultScreen()
}