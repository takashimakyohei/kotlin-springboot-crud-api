package com.example.kotlinspringbootcrudapi.usecase

import com.example.kotlinspringbootcrudapi.domain.entity.Book
import com.example.kotlinspringbootcrudapi.infrastructure.repository.BookJpaRepository
import com.example.kotlinspringbootcrudapi.presentation.controller.BookUpdateRequest
import org.springframework.stereotype.Service

@Service
class UpdateBookUseCase(
    private val bookJpaRepository: BookJpaRepository
) {
    fun execute(id: Long, request: BookUpdateRequest): Book? {
        val model = bookJpaRepository.findById(id).orElse(null)
        return if (model != null) {
            val updated = model.copy(
                title = request.title ?: model.title,
                author = request.author ?: model.author,
                price = request.price ?: model.price
            )
            bookJpaRepository.save(updated)
        } else {
            null
        }
    }
}
