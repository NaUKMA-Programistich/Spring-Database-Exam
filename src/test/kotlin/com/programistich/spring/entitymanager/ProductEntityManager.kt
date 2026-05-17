package com.programistich.spring.entitymanager

import com.programistich.spring.entity.Order
import com.programistich.spring.entity.Product
import com.programistich.spring.jparepository.EmployeeJpaRepository
import com.programistich.spring.jparepository.OrderJpaRepository
import com.programistich.spring.jparepository.ProductJpaRepository
import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager

@DataJpaTest
class ProductEntityManager @Autowired constructor(
    private val entityManager: TestEntityManager,
    private val productRepository: ProductJpaRepository,
) {

    @Test
    fun `find order by ID simple`() {
        val product = Product(name = "Table", price = 10.9)
        entityManager.persist(product)
        entityManager.flush()

        val foundOrder = productRepository.findById(1)
        Assertions.assertTrue(foundOrder.isPresent)
        Assertions.assertEquals(product, foundOrder.get())
    }
}