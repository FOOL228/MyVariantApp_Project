package com.example.myvariantapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myvariantapp.ui.theme.MyVariantAppTheme
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyVariantAppTheme {
                AppNavigation()
            }
        }
    }
}

// 1. Модель данных
data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val year: String,
    val description: String
)

// Тестовый список
val sampleBooks = listOf(
    Book(1, "Мастер и Маргарита", "М. Булгаков", "1940", "Роман о дьяволе, посетившем Москву 1930-х годов."),
    Book(2, "Преступление и наказание", "Ф. Достоевский", "1866", "История бывшего студента Раскольникова."),
    Book(3, "Война и мир", "Л. Толстой", "1869", "Эпопея о русском обществе в эпоху войн с Наполеоном."),
    Book(4, "Три товарища", "Э. М. Ремарк", "1936", "История дружбы и любви на фоне послевоенной Германии."),
    Book(5, "1984", "Дж. Оруэлл", "1949", "Антиутопия о тоталитарном режиме Большого Брата."),
    Book(6, "Гарри Поттер", "Дж. Роулинг", "1997", "Мальчик, который выжил, учится в школе магии Хогвартс."),
    Book(7, "Дюна", "Ф. Герберт", "1965", "Фантастическая сага о пустынной планете Арракис.")
)

// --- НАВИГАЦИЯ ---
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            MainScreen(
                onBookClick = { id ->
                    navController.navigate("details/$id")
                }
            )
        }
        composable(
            route = "details/{itemId}",
            arguments = listOf(navArgument("itemId") { type = NavType.IntType })
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getInt("itemId") ?: 0
            val book = sampleBooks.find { it.id == itemId }

            if (book != null) {
                DetailScreen(book = book, onBackClick = { navController.popBackStack() })
            }
        }
    }
}

// --- ПЕРВЫЙ ЭКРАН (СПИСОК) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onBookClick: (Int) -> Unit,
    viewModel: ListViewModel = viewModel() // Получаем ViewModel
) {
    // Подписываемся на состояние
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current

    Scaffold(
        topBar = { TopAppBar(title = { Text("Моя библиотека") }) }
    ) { paddingValues ->
        Column(
            modifier = Modifier.padding(paddingValues).padding(16.dp).fillMaxSize()
        ) {
            // Поле поиска теперь берет данные из ViewModel
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = { viewModel.onSearchQueryChange(it) },
                label = { Text("Поиск по названию...") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            // Список тоже берет данные из ViewModel
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(uiState.books) { book ->
                    BookCard(book) {
                        Toast.makeText(context, "Открываем: ${book.title}", Toast.LENGTH_SHORT).show()
                        onBookClick(book.id)
                    }
                }
            }
        }
    }
}

@Composable
fun BookCard(book: Book, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = book.title, fontSize = 18.sp, style = MaterialTheme.typography.titleMedium)
            Text(text = "Автор: ${book.author}", fontSize = 14.sp)
            Text(text = "Год: ${book.year}", fontSize = 14.sp)
        }
    }
}

// --- ВТОРОЙ ЭКРАН (ДЕТАЛИ) ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(book: Book, onBackClick: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Детали") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier.padding(paddingValues).padding(16.dp).fillMaxSize()
        ) {
            Text(text = book.title, fontSize = 24.sp, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Автор: ${book.author}", fontSize = 18.sp)
            Text(text = "Год издания: ${book.year}", fontSize = 18.sp)
            Spacer(modifier = Modifier.height(24.dp))
            Text(text = "Описание:", fontSize = 18.sp, style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = book.description, fontSize = 16.sp)
        }
    }
}