package com.sathya.restapi.employeeapp.controller;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.employeeapp.models.Employee;
import com.sathya.restapi.employeeapp.service.EmployeeServices;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController{
	
	
	
	@Autowired
	EmployeeServices employeeServices;
	
//	@GetMapping("/greet")
//	
//	public String greet() {
//		return "hello sathya";
//	}
//	
//
	
	
//	ADD THE NEW EMP OBJECT => (POST)
	@PostMapping("/save")
	public ResponseEntity<Employee> saveEmployee(@RequestBody @Valid Employee employee){
		
		Employee mainEmployee = employeeServices.saved(employee);
		
		return ResponseEntity.status(HttpStatus.CREATED)
				             .header("info", "Data saved successfully")
				             .body(mainEmployee);
		
	}
	
//	ADD MULTIPLE EMPLOYEES
	@PostMapping("/saveAll")
	public ResponseEntity<List<Employee>> saveAllEmployees(@RequestBody List<Employee> employees){
		
		List<Employee> savedemployees = employeeServices.saveAllEmps(employees);
		
		return ResponseEntity.ok(savedemployees);
		
	}
	
	
	
	
	
	
	
	
	
	@GetMapping("/getall")
	public ResponseEntity<List<Employee>> getAllEmployees(){
	 List<Employee> employees	= employeeServices.getAll();
	 
	 return ResponseEntity.status(HttpStatus.OK)
			              .header("info", "retrived successfully")
			              .body(employees);
             
	}
	
	
//	GET ELEMENT BY ID   => (DELETE)
	
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Long id){
		
		Employee employee = employeeServices.getEmpbyId(id);
		
		return ResponseEntity.ok(employee);
	}
	
	
	
//	GET ALL EMPLOYEE COUNT
	@GetMapping("/getAllCount")
	public ResponseEntity<Integer> getAllEmpCount(){
		Integer count = employeeServices.getAllCountEmps();
		
		return ResponseEntity.ok(count);
	}
	
	
	
	
	
	
	
//	DELETE ELEMENT BY ID    => (DELETE)
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployeeById(@PathVariable("id") Long id){
		
		 employeeServices.deleteById(id);
		 
		return ResponseEntity.noContent().build();
		
	}
	
	
//	DELETE all EMPS    => (DELETE)
	
	@DeleteMapping("/deleteAll")
	public ResponseEntity<Void> deleteAllEMployees(){
		
		employeeServices.deleteAllEmps();
		
		return ResponseEntity.noContent().build();
	}
	
	
	
	
	
	
	
	
//	UPDATE THE COMPLETE OBJECT => (PUT)
	
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable("id") Long id, @RequestBody Employee updatedEmployeeDetails){
		
      Employee employee =	employeeServices.updateById(id, updatedEmployeeDetails);
		
	  return ResponseEntity.status(HttpStatus.OK)
			                .header("info", "Updated successfully")
			                .body(employee);
	}
	
	
	
	
	
	
	
	
	
	
	
//	UPDATE THE SPECIFIC FEILD => (PATCH)

	
//	@PatchMapping("/{id}")
//	public ResponseEntity<Employee> updateEmployeeSpecificFeild(@PathVariable("id") Long id, @RequestParam("salary") double salary){
//		
//	  Employee employee = employeeServices.updateSpecificFeild(id, salary);
//	  
//	  return ResponseEntity.status(HttpStatus.OK)
//              .header("info", "Updated successfully")
//              .body(employee);
//	  
//	}
	
	
	@PatchMapping("/{id}")
	public ResponseEntity<Employee> updateEmployeeFields(  @PathVariable("id") Long id,   @RequestBody Map<String, Object> updates) {

	    Employee employee = employeeServices.updateSpecificFeild(id, updates);

	    return ResponseEntity.ok(employee);
	}


}
