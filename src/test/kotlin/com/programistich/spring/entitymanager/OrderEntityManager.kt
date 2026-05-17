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
class OrderEntityManager @Autowired constructor(
    private val entityManager: TestEntityManager,
    private val employeeRepository: EmployeeJpaRepository,
    private val productRepository: ProductJpaRepository,
    private val orderRepository: OrderJpaRepository
) {

    @Test
    fun `find order by ID hard`() {
        val product = Product(name = "Table", price = 10.9)
        entityManager.persist(product)

        val order = Order(product = product, quantity = 1)
        entityManager.persist(order)

        entityManager.flush()

        val foundOrder = orderRepository.findById(1)
        Assertions.assertTrue(foundOrder.isPresent)
        Assertions.assertEquals(order, foundOrder.get())
    }
}