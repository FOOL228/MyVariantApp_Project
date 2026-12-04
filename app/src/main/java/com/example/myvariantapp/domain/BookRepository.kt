package com.example.myvariantapp.domain

import com.example.myvariantapp.Book

interface BookRepository {
    suspend fun getBooks(): List<Book>
}