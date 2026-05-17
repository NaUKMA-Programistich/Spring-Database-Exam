package com.programistich.spring.jdbctemplate

import com.programistich.spring.entity.Order
import com.programistich.spring.entity.Product
import com.programistich.spring.entity.Waste
import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.jdbc.core.query
import org.springframework.stereotype.Component

@Component
class JdbcTemplateRepository(
    private val jdbcTemplate: JdbcTemplate
) {

    fun addWaste(waste: Waste) {
        val sql = "INSERT INTO waste (name, quantity, unit) VALUES (?, ?, ?)"
        jdbcTemplate.update(sql, waste.name, waste.quantity, waste.unit)
    }

    fun removeAll() {
        val sql = "DELETE FROM waste"
        jdbcTemplate.update(sql)
    }

    fun getAllWaste(): List<Waste> {
        val sql = "SELECT * FROM waste"
        return jdbcTemplate.query(sql) { rs, _ ->
            Waste(
                id = rs.getLong("id"),
                name = rs.getString("name"),
                quantity = rs.getDouble("quantity"),
                unit = rs.getString("unit")
            )
        }
    }

    fun getWasteByLikeUnit(unit: String): List<Waste> {
        val sql = "SELECT * FROM waste WHERE unit LIKE ?"
        return jdbcTemplate.query(sql, { rs, _ ->
            Waste(
                id = rs.getLong("id"),
                name = rs.getString("name"),
                quantity = rs.getDouble("quantity"),
                unit = rs.getString("unit")
            )
        }, "%$unit%")
    }
}