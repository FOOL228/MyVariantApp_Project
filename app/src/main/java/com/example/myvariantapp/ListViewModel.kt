package com.example.myvariantapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myvariantapp.data.BookRepositoryImpl
import com.example.myvariantapp.domain.GetBooksUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ListUiState(
    val books: List<Book> = emptyList(),
    val searchQuery: String = ""
)

class ListViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(ListUiState())
    val uiState: StateFlow<ListUiState> = _uiState.asStateFlow()

    // Создаем Repository и UseCase вручную (как просят в задании)
    private val repository = BookRepositoryImpl()
    private val getBooksUseCase = GetBooksUseCase(repository)

    // Список всех книг для поиска
    private var allBooks: List<Book> = emptyList()

    init {
        // Загружаем данные через UseCase
        viewModelScope.launch {
            allBooks = getBooksUseCase()
            _uiState.value = _uiState.value.copy(books = allBooks)
        }
    }

    fun onSearchQueryChange(query: String) {
        _uiState.value = _uiState.value.copy(
            searchQuery = query,
            books = allBooks.filter { it.title.contains(query, ignoreCase = true) }
        )
    }
}