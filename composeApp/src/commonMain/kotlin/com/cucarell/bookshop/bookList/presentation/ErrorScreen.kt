package com.cucarell.bookshop.bookList.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
fun ErrorScreen(
    message: String,
    modifier: Modifier = Modifier,
    onRetryClick: (() -> Unit)? = null,
    onDismissClick: (() -> Unit)? = null,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(
            imageVector = Icons.Default.Warning,
            contentDescription = "Error",
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier
                .size(64.dp)
                .padding(bottom = 16.dp)
        )
        Text(
            text = "Oops! Something went wrong",
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.error,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Text(
            text = "Error message: $message",
            color = MaterialTheme.colorScheme.onErrorContainer,
            modifier = Modifier
                .background(
                    color = MaterialTheme.colorScheme.errorContainer,
                    shape = RoundedCornerShape(percent = 16)
                )
                .padding(16.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        ButtonsError(onRetryClick = onRetryClick, onDismissClick = onDismissClick)
    }
}

@Composable
private fun ButtonsError(
    onRetryClick: (() -> Unit)?,
    onDismissClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
) {
    if (onRetryClick == null && onDismissClick == null) return

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
    ) {
        if (onRetryClick != null) {
            Button(onClick = onRetryClick) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Retry",
                    modifier = Modifier
                        .padding(end = 8.dp)
                )
                Text("Retry")
            }
        }

        if (onDismissClick != null) {
            Button(onClick = onDismissClick) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Dismiss",
                    modifier = Modifier
                        .padding(end = 8.dp)
                )
                Text("Dismiss")
            }
        }
    }
}

@Preview
@Composable
private fun ErrorScreenEmptyPreview() = MaterialTheme {
    val message = "A migration from 1 to 2 was required but was not found." +
            " Please provide the necessary Migration path via RoomDatabase." +
            "Builder.addMigration(..) or allow for destructive migrations" +
            " via one of the RoomDatabase.Builder." +
            "fallbackToDestructiveMigration* functions."
    ErrorScreen(message = message, modifier = Modifier)
}

@Preview
@Composable
private fun ErrorScreenFullPreview() = MaterialTheme {
    val message = "A migration from 1 to 2 was required but was not found." +
            " Please provide the necessary Migration path via RoomDatabase." +
            "Builder.addMigration(..) or allow for destructive migrations" +
            " via one of the RoomDatabase.Builder." +
            "fallbackToDestructiveMigration* functions."
    ErrorScreen(message = message, modifier = Modifier, onRetryClick = {}, onDismissClick = {})
}

@Preview
@Composable
private fun ErrorScreenOncePreview() = MaterialTheme {
    val message = "A migration from 1 to 2 was required but was not found." +
            " Please provide the necessary Migration path via RoomDatabase." +
            "Builder.addMigration(..) or allow for destructive migrations" +
            " via one of the RoomDatabase.Builder." +
            "fallbackToDestructiveMigration* functions."
    ErrorScreen(message = message, modifier = Modifier, onRetryClick = {})
}
