package com.sathya.restapi.employeeapp.respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sathya.restapi.employeeapp.models.Employee;


@Repository
public interface EmployeeRespository extends JpaRepository<Employee, Long> {

}
