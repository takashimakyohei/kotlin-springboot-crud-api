package com.example.kotlinspringbootcrudapi.usecase

import com.example.kotlinspringbootcrudapi.infrastructure.repository.BookJpaRepository
import org.springframework.stereotype.Service

@Service
class DeleteBookUseCase(
    private val bookJpaRepository: BookJpaRepository
) {
    fun execute(id: Long) {
        bookJpaRepository.deleteById(id)
    }
}
