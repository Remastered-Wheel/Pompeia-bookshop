package com.cucarell.bookshop.saveBook.state

import androidx.compose.runtime.State

data class SaveBookState(
    val viewModel: State<SaveBookViewModelState>,
    val holder: SaveBookHolderState,
)
