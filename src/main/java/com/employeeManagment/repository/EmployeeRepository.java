package com.employeeManagment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employeeManagment.entity.Employee;

import jakarta.persistence.EntityManager;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

	
}
