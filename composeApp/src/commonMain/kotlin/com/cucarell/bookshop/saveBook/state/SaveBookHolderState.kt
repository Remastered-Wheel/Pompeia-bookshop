package com.cucarell.bookshop.saveBook.state

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.mapSaver
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList

data class SaveBookHolderState(
    val isbn: TextFieldState = TextFieldState(),
    val title: TextFieldState = TextFieldState(),
    val authors: SnapshotStateList<String> = mutableStateListOf(),
    val author: TextFieldState = TextFieldState(),
)

// Saver need Bundle to store
// https://developer.android.com/reference/android/os/Bundle
// Strings, Array or Serializable
val SaveBookHolderStateSaver: Saver<SaveBookHolderState, Any> = mapSaver(
    save = {
        mapOf(
            "isbn" to it.isbn.text.toString(),
            "title" to it.title.text.toString(),
            "authors" to it.authors.toTypedArray(),
            "author" to it.author.text.toString(),
        )
    },
    restore = {
        @Suppress("UNCHECKED_CAST")
        val authors = (it["authors"] as Array<String>).toList().toMutableStateList()

        SaveBookHolderState(
            isbn = TextFieldState(it["isbn"] as String),
            title = TextFieldState(it["title"] as String),
            authors = authors,
            author = TextFieldState(it["author"] as String),
        )
    },
)
