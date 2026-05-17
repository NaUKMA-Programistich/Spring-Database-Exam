package com.programistich.spring.jparepository

import com.programistich.spring.entity.Employee
import com.programistich.spring.entity.Waste
import org.springframework.data.jpa.repository.JpaRepository

interface WasteJpaRepository: JpaRepository<Waste, Long>

