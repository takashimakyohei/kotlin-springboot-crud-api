package com.example.kotlinspringbootcrudapi.presentation.controller

import com.example.kotlinspringbootcrudapi.usecase.GetBookListUseCase
import com.example.kotlinspringbootcrudapi.usecase.GetBookDetailUseCase
import com.example.kotlinspringbootcrudapi.usecase.RegisterBookUseCase
import com.example.kotlinspringbootcrudapi.usecase.UpdateBookUseCase
import com.example.kotlinspringbootcrudapi.usecase.DeleteBookUseCase
import com.example.kotlinspringbootcrudapi.domain.entity.Book
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/books")
class BookController(
    private val getBookListUseCase: GetBookListUseCase,
    private val getBookDetailUseCase: GetBookDetailUseCase,
    private val registerBookUseCase: RegisterBookUseCase,
    private val updateBookUseCase: UpdateBookUseCase,
    private val deleteBookUseCase: DeleteBookUseCase
) {
    @GetMapping
    fun index(): List<Book> {
        return getBookListUseCase.execute()
    }

    @GetMapping("/{id}")
    fun detail(@PathVariable id: Long): Book? {
        return getBookDetailUseCase.execute(id)
    }

    @PostMapping
    fun register(@RequestBody request: BookCreateRequest): ResponseEntity<Book> {
        val registeredBook = registerBookUseCase.execute(request)
        return ResponseEntity.status(201).body(registeredBook)
    }

    @PutMapping("/{id}")
    fun update(
        @PathVariable id: Long,
        @RequestBody request: BookUpdateRequest
    ): ResponseEntity<Book> {
        val updatedBook = updateBookUseCase.execute(id, request)
        return if (updatedBook != null) {
            ResponseEntity.ok(updatedBook)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Long): ResponseEntity<Void> {
        deleteBookUseCase.execute(id)
        return ResponseEntity.noContent().build()
    }
}

data class BookCreateRequest(
    val title: String,
    val author: String,
    val price: Int
)

data class BookUpdateRequest(
    val title: String? = null,
    val author: String? = null,
    val price: Int? = null
)
