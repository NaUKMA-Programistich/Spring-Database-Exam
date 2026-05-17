package com.programistich.spring.entity

import jakarta.persistence.*

// вироби
@Entity
@Table
data class Product(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val name: String = "",
    val price: Double = 0.0,
)