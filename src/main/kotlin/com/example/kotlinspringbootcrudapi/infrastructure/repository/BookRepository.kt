package com.example.kotlinspringbootcrudapi.infrastructure.repository

import com.example.kotlinspringbootcrudapi.domain.entity.Book
import com.example.kotlinspringbootcrudapi.domain.repository.BookRepository
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface BookRepository : BookRepository, JpaRepository<Book, Long>
