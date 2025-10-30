package com.cucarell.bookshop.saveBook

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList

data class SaveBookStates(
    val isbn: TextFieldState = TextFieldState(),
    val title: TextFieldState = TextFieldState(),
    val authors: SnapshotStateList<String> = mutableStateListOf(),
    val author: TextFieldState = TextFieldState(),
)
