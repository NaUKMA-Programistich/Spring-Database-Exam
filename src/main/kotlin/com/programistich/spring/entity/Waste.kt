package com.programistich.spring.entity

import jakarta.persistence.*

// відходи
@Entity
@Table
data class Waste(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val name: String = "",
    val quantity: Double = 0.0,
    val unit: String = ""
)
