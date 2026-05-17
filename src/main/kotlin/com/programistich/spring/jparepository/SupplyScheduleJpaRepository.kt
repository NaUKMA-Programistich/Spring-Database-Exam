package com.programistich.spring.jparepository

import com.programistich.spring.entity.Employee
import com.programistich.spring.entity.SupplySchedule
import org.springframework.data.jpa.repository.JpaRepository

interface SupplyScheduleJpaRepository: JpaRepository<SupplySchedule, Long>

