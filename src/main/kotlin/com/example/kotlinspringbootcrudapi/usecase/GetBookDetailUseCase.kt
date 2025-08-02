package com.example.kotlinspringbootcrudapi.usecase

import com.example.kotlinspringbootcrudapi.domain.entity.Book
import com.example.kotlinspringbootcrudapi.infrastructure.repository.BookJpaRepository
import org.springframework.stereotype.Service

@Service
class GetBookDetailUseCase(
    private val bookJpaRepository: BookJpaRepository
) {
    fun execute(id: Long): Book? = bookJpaRepository.findById(id).orElse(null)
}
