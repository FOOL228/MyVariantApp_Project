package com.example.myvariantapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myvariantapp.ui.theme.MyVariantAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyVariantAppTheme {
                MainScreen()
            }
        }
    }
}

// Модель данных (Книга)
data class Book(
    val title: String,
    val author: String,
    val year: String
)

// Список книг для теста
val sampleBooks = listOf(
    Book("Мастер и Маргарита", "М. Булгаков", "1940"),
    Book("Преступление и наказание", "Ф. Достоевский", "1866"),
    Book("Война и мир", "Л. Толстой", "1869"),
    Book("Три товарища", "Э. М. Ремарк", "1936"),
    Book("1984", "Дж. Оруэлл", "1949"),
    Book("Гарри Поттер", "Дж. Роулинг", "1997"),
    Book("Дюна", "Ф. Герберт", "1965")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    var searchText by remember { mutableStateOf("") }
    val filteredBooks = sampleBooks.filter { it.title.contains(searchText, ignoreCase = true) }
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Моя библиотека") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text("Поиск по названию...") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filteredBooks) { book ->
                    BookCard(book) {
                        Toast.makeText(context, "Выбрана книга: ${book.title}", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
}

@Composable
fun BookCard(book: Book, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = book.title,
                fontSize = 18.sp,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Автор: ${book.author}",
                fontSize = 14.sp
            )
            Text(
                text = "Год: ${book.year}",
                fontSize = 14.sp
            )
        }
    }
}