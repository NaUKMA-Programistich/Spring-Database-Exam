package com.programistich.spring.entity

import jakarta.persistence.*
import java.time.LocalDate

// графік постачання
@Entity
@Table
data class SupplySchedule(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    @ManyToOne
    @JoinColumn(name = "raw_material_id")
    val rawMaterial: RawMaterial = RawMaterial(),
    val deliveryDate: LocalDate = LocalDate.now(),
    val quantity: Double = 0.0
)