package com.cucarell.bookshop.utils.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun IsLoadingScreen(modifier: Modifier = Modifier) =
    IsWaitingScreen("Loading...", modifier = modifier)

@Composable
fun IsSavingScreen(modifier: Modifier = Modifier) =
    IsWaitingScreen("Saving...", modifier = modifier)

@Composable
fun IsWaitingScreen(text: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        CircularProgressIndicator(Modifier.size(48.dp))
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
    }
}

@Preview
@Composable
private fun IsLoadingScreenPreview() = MaterialTheme {
    IsLoadingScreen()
}

@Preview
@Composable
private fun IsSavingScreenPreview() = MaterialTheme {
    IsSavingScreen()
}
