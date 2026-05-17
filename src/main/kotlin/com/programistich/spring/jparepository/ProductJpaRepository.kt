package com.programistich.spring.jparepository

import com.programistich.spring.entity.Product
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

interface ProductJpaRepository: JpaRepository<Product, Long> {
    fun findByNameContaining(name: String): List<Product>
    fun findByPriceLessThan(price: Double): List<Product>
}

