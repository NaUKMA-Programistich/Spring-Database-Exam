package com.programistich.spring.entity

import jakarta.persistence.*

// цехи
@Entity
@Table
data class Workshop(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val name: String = "",
    @OneToMany(mappedBy = "workshop")
    val employees: List<Employee> = emptyList()
)
