package com.example.kotlinspringbootcrudapi.usecase

import com.example.kotlinspringbootcrudapi.domain.entity.Book
import com.example.kotlinspringbootcrudapi.infrastructure.repository.BookJpaRepository
import com.example.kotlinspringbootcrudapi.presentation.controller.BookCreateRequest
import org.springframework.stereotype.Service

@Service
class RegisterBookUseCase(
    private val bookJpaRepository: BookJpaRepository
) {
    fun execute(request: BookCreateRequest): Book {
        val book = Book(
            title = request.title,
            author = request.author,
            price = request.price
        )
        return bookJpaRepository.save(book)
    }
}
