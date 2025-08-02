package com.example.kotlinspringbootcrudapi.usecase

import com.example.kotlinspringbootcrudapi.domain.entity.Book
import com.example.kotlinspringbootcrudapi.infrastructure.repository.BookJpaRepository
import org.springframework.stereotype.Service

@Service
class GetBookListUseCase(
    private val bookJpaRepository: BookJpaRepository
) {
    fun execute(): List<Book> = bookJpaRepository.findAll()
}
