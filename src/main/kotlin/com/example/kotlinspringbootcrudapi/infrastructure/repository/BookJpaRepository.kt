package com.example.kotlinspringbootcrudapi.infrastructure.repository

import com.example.kotlinspringbootcrudapi.domain.entity.Book
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface BookJpaRepository : JpaRepository<Book, Long>
