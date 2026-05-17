package com.programistich.spring.jparepository

import com.programistich.spring.entity.Employee
import org.springframework.data.jpa.repository.JpaRepository

interface EmployeeJpaRepository: JpaRepository<Employee, Long>

