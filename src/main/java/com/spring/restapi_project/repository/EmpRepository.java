package com.spring.restapi_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.restapi_project.models.Employee;

@Repository
public interface EmpRepository extends JpaRepository<Employee, Long> {

}
