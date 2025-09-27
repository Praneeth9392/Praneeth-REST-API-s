package com.sathya.restapi.employeeapp.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sathya.restapi.employeeapp.Exceptions.EmployeeNotFoundException;
import com.sathya.restapi.employeeapp.Exceptions.IllegalDepartmentException;
import com.sathya.restapi.employeeapp.controller.EmployeeController;
import com.sathya.restapi.employeeapp.models.Employee;
import com.sathya.restapi.employeeapp.respository.EmployeeRespository;


@Service
public class EmployeeServices {

   
	@Autowired
	EmployeeRespository employeeRespository;

   
	public Employee saved(Employee employee) {

    // 1. Name normalization
    String name = employee.getName().trim();
    name = name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
    employee.setName(name);

    // 2. Department validation + normalization
    String dept = employee.getDept().trim();
    if (dept.equalsIgnoreCase("HR")) {
        dept = "HR";
    } else if (dept.equalsIgnoreCase("Developer")) {
        dept = "dev";
    } else if (dept.equalsIgnoreCase("Tester")) {
        dept = "Tester";
    } else {
        throw new IllegalDepartmentException("Department is not valid. Allowed: HR, Developer, Tester");
    }
    employee.setDept(dept);

    // 3. Salary rules
    double salary = employee.getSalary();
    if (salary > 30000) {
        salary += (salary * 0.10);  // bonus
    }
    salary -= (salary * 0.05);     // PF deduction
    salary -= (salary * 0.30);     // tax deduction
    employee.setSalary(salary);

    // 4. Gender normalization
    String gender = employee.getGender().trim();
    if (gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("M")) {
        employee.setGender("M");
    } else if (gender.equalsIgnoreCase("Female") || gender.equalsIgnoreCase("F")) {
        employee.setGender("F");
    } else {
        throw new RuntimeException("Gender is not valid. Allowed: Male/Female or M/F");
    }

    return employeeRespository.save(employee);
}

	
//	saving multiple employees
    public List<Employee> saveAllEmps(List<Employee> employees) {
		
		return employeeRespository.saveAll(employees);
	}

    
    

	
	public List<Employee> getAll() {
		
	  List<Employee> employees =	employeeRespository.findAll();
	
	  return employees;
	  
	}

//	GET ELEMENT BY ID
	public Employee getEmpbyId(Long id) {
		Optional<Employee> optEmployee = employeeRespository.findById(id);
		
		return optEmployee.orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found with id "+id));	
	}
	
	
//	GET EMPLOYEE COUNT
	public Integer getAllCountEmps()  {
	Integer count =	(int) employeeRespository.count();
	return count;
		
	}	
	
	
	
	
	
	
	


//	DELETE ELEMENT BY ID
	public void deleteById(Long id) {
		
		if(employeeRespository.existsById(id)) {
			employeeRespository.deleteById(id);
		}
		else {
			throw new EmployeeNotFoundException("Employee Not Found with id "+id);
		}
	}
	
	
//	DELETE all employees
	public void deleteAllEmps() {
		
		employeeRespository.deleteAll();
		
	}
	
	
	
	

// put	

	public Employee updateById(Long id, Employee updatedEmployeeDetails) {
		
//		find the employee by id
	Optional<Employee> optionalEmployee	= employeeRespository.findById(id);
	
//	upadte the exsiting employee with updatedemployeeDetails
//	 Employee existingEmployee =  optionalEmployee.orElseThrow(() -> new RuntimeException("Employee Not Found with id"+id));
	 Employee existingEmployee =  optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException("Employee Not Found with id"+id));
	 
	 existingEmployee.setName(updatedEmployeeDetails.getName());
	 existingEmployee.setSalary(updatedEmployeeDetails.getSalary());
	 existingEmployee.setDept(updatedEmployeeDetails.getDept());
	 existingEmployee.setGender(updatedEmployeeDetails.getGender());
	 
//	 save the details
	 return employeeRespository.save(existingEmployee);
		
	}
	

	
//	patch

	public Employee updateSpecificFeild(Long id, Map<String, Object> updates) {
		Optional<Employee>	 optionalEmployee= employeeRespository.findById(id);
		 
		 Employee existingEmp= optionalEmployee.orElseThrow(()-> new EmployeeNotFoundException("Employee Not Found with id "+id));	;
		 
		 
		 updates.forEach((k,v)->{
			 
			 switch (k) {
			case "name": existingEmp.setName((String)v);
			             break;
			case "salary": existingEmp.setSalary(((Number)v).doubleValue());
	                     break;
	        
			case "dept": existingEmp.setDept((String)v);
	                      break;
	        
			case "gender": existingEmp.setGender((String)v);
	                     break;
			default:
				throw new IllegalArgumentException("Unexpected value: " + k);
			}
			 
		 });
		 
		 return employeeRespository.save(existingEmp);
	}

	

	




	


	
	
	


	





		

//	public Employee updateSpecificFeild(Long id, double salary) {
//		
////		find the employee by id
//	Optional<Employee> optionalEmployee	= employeeRespository.findById(id);
//	
////	upadte the exsiting employee with updatedemployeeDetails
//	 Employee existingEmployee =  optionalEmployee.orElseThrow(() -> new RuntimeException("Employee Not Found with id"+id));
//	 
//	  existingEmployee.setSalary(salary);
//	  
////		 save the details
//		 return employeeRespository.save(existingEmployee);
//		
//	}


}
