package com.example.myvariantapp.domain

import com.example.myvariantapp.Book

class GetBooksUseCase(private val repository: BookRepository) {
    suspend operator fun invoke(): List<Book> {
        return repository.getBooks()
    }
}