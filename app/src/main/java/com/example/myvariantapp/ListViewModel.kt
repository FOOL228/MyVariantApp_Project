package com.example.myvariantapp

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

// 1. UiState - одно состояние для всего экрана
data class ListUiState(
    val books: List<Book> = emptyList(),
    val searchQuery: String = ""
)

class ListViewModel : ViewModel() {
    // Приватный изменяемый поток
    private val _uiState = MutableStateFlow(ListUiState())

    // Публичный (только для чтения) поток
    val uiState: StateFlow<ListUiState> = _uiState.asStateFlow()

    // Тестовый список книг (перенесли сюда из экрана)
    private val allBooks = listOf(
        Book(1, "Мастер и Маргарита", "М. Булгаков", "1940", "Роман о дьяволе, посетившем Москву 1930-х годов."),
        Book(2, "Преступление и наказание", "Ф. Достоевский", "1866", "История бывшего студента Раскольникова."),
        Book(3, "Война и мир", "Л. Толстой", "1869", "Эпопея о русском обществе в эпоху войн с Наполеоном."),
        Book(4, "Три товарища", "Э. М. Ремарк", "1936", "История дружбы и любви на фоне послевоенной Германии."),
        Book(5, "1984", "Дж. Оруэлл", "1949", "Антиутопия о тоталитарном режиме Большого Брата."),
        Book(6, "Гарри Поттер", "Дж. Роулинг", "1997", "Мальчик, который выжил, учится в школе магии Хогвартс."),
        Book(7, "Дюна", "Ф. Герберт", "1965", "Фантастическая сага о пустынной планете Арракис.")
    )

    // Инициализация при создании ViewModel
    init {
        _uiState.value = ListUiState(books = allBooks)
    }

    // Функция для обновления поиска (вызывается из UI)
    fun onSearchQueryChange(query: String) {
        _uiState.value = _uiState.value.copy(
            searchQuery = query,
            books = allBooks.filter { it.title.contains(query, ignoreCase = true) }
        )
    }
}