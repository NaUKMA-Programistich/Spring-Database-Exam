package com.programistich.spring.entity

import jakarta.persistence.*

// замовлення
@Entity
@Table(name = "orders")
data class Order(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    @ManyToOne
    @JoinColumn(name = "product_id")
    val product: Product = Product(),
    val quantity: Int = 0
)
