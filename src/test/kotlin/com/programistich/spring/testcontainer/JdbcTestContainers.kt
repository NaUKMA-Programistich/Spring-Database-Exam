package com.programistich.spring.testcontainer

import com.programistich.spring.entity.Waste
import com.programistich.spring.jdbctemplate.JdbcTemplateRepository
import junit.framework.TestCase.assertEquals
import org.junit.After
import org.junit.Before
import org.junit.jupiter.api.Test
import org.junit.runner.RunWith
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.DynamicPropertyRegistry
import org.springframework.test.context.DynamicPropertySource
import org.springframework.test.context.junit4.SpringRunner
import org.springframework.test.util.TestSocketUtils
import org.testcontainers.containers.PostgreSQLContainer
import kotlin.test.AfterTest
import kotlin.test.BeforeTest

@RunWith(SpringRunner::class)
@SpringBootTest
class JdbcTestContainers @Autowired constructor(
    private val repository: JdbcTemplateRepository
) {

    companion object {
        private val postgresql = PostgreSQLContainer("postgres:13.4")
            .withUsername("test")
            .withPassword("test")
            .withDatabaseName("test")

        @DynamicPropertySource
        fun properties(registry: DynamicPropertyRegistry) {
            registry.add("spring.datasource.url", postgresql::getJdbcUrl)
            registry.add("spring.datasource.username", postgresql::getUsername)
            registry.add("spring.datasource.password", postgresql::getPassword)
            registry.add("local.server.port", TestSocketUtils::findAvailableTcpPort)
        }
    }

    private val waste = listOf(
        Waste(name = "Waste 1", quantity = 100.0, unit = "kg"),
        Waste(name = "Waste 2", quantity = 200.0, unit = "kgr"),
        Waste(name = "Waste 3", quantity = 300.0, unit = "kga"),
        Waste(name = "Not", quantity = 50.0, unit = "mg")
    )

    @Before fun setup() {
        postgresql.start()
    }

    @After fun tearDown() {
        postgresql.stop()
    }

    @BeforeTest fun setupTest() {
        waste.forEach(repository::addWaste)
    }

    @AfterTest fun tearDownTest() {
        repository.removeAll()
    }

    @Test
    fun findAllWaste() {
        val allWaste = repository.getAllWaste()
        assertEquals(allWaste.count(), 4)
    }

    @Test
    fun findWasteByUnit() {
        val allWaste = repository.getWasteByLikeUnit("kg")
        assertEquals(allWaste.count(), 3)
    }
}

