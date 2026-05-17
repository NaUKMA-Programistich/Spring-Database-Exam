package com.programistich.spring.jparepository

import com.programistich.spring.entity.Employee
import com.programistich.spring.entity.RawMaterial
import org.springframework.data.jpa.repository.JpaRepository

interface RawMaterialJpaRepository: JpaRepository<RawMaterial, Long>

