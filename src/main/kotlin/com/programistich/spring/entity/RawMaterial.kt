package com.programistich.spring.entity

import jakarta.persistence.*


// сировина
@Entity
@Table(name = "raw_material")
data class RawMaterial(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val name: String = "",
    val quantity: Double = 0.0,
    val unit: String = "",
)