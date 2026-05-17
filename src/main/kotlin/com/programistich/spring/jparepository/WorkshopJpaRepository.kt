package com.programistich.spring.jparepository

import com.programistich.spring.entity.Employee
import com.programistich.spring.entity.Workshop
import org.springframework.data.jpa.repository.JpaRepository

interface WorkshopJpaRepository: JpaRepository<Workshop, Long>

