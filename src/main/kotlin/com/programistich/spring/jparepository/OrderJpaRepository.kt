package com.programistich.spring.jparepository

import com.programistich.spring.entity.Employee
import com.programistich.spring.entity.Order
import org.springframework.data.jpa.repository.JpaRepository

interface OrderJpaRepository: JpaRepository<Order, Long>

