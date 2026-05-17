package com.programistich.spring.datajpatest

import com.programistich.spring.entity.Product
import com.programistich.spring.jparepository.ProductJpaRepository
import org.junit.jupiter.api.BeforeAll
import org.junit.jupiter.api.Test
import org.junit.runner.RunWith
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest
import org.springframework.test.context.junit4.SpringRunner
import kotlin.test.BeforeTest
import kotlin.test.assertEquals

@RunWith(SpringRunner::class)
@DataJpaTest(properties = [
    "spring.datasource.url=jdbc:h2:test",
    "spring.datasource.username=test",
    "spring.datasource.password=test",
    "spring.jpa.hibernate.ddl-auto=create-drop"
])
class ProductDataJpaTest {
    @Autowired
    private lateinit var productJpaRepository: ProductJpaRepository


    private val date = listOf(
        Product(name = "Product 1", price = 100.0),
        Product(name = "Product 2", price = 200.0),
        Product(name = "Product 3", price = 300.0),
        Product(name = "Not", price = 50.0)
    )

    @BeforeTest
    fun init() {
        productJpaRepository.saveAll(date)
    }

    @Test fun findProductByName() {
        val products = productJpaRepository.findByNameContaining("Product")
        assertEquals(3, products.count())
    }

    @Test fun findByLessPrice() {
        val products = productJpaRepository.findByPriceLessThan(200.0)
        assertEquals(2, products.count())
    }
}