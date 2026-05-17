package com.programistich.spring.entity

import jakarta.persistence.*

// працівники
@Entity
@Table
data class Employee(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val firstName: String = "",
    val lastName: String = "",
    val position: String = "",
    @ManyToOne
    @JoinColumn(name = "workshop_id")
    val workshop: Workshop = Workshop()
)

