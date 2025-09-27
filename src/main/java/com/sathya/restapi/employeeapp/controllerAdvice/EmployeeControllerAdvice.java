package com.sathya.restapi.employeeapp.controllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.sathya.restapi.employeeapp.Exceptions.EmployeeNotFoundException;
import com.sathya.restapi.employeeapp.Exceptions.IllegalDepartmentException;
import com.sathya.restapi.employeeapp.models.APIErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {
	
	@ExceptionHandler(EmployeeNotFoundException.class)
	public ResponseEntity<APIErrorResponse> handleNotFound(EmployeeNotFoundException ex){
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
		apiErrorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				             .header("error info", "The Emp NOT FOUND")
				             .body(apiErrorResponse);
	}
	
	
	
	
	@ExceptionHandler(IllegalDepartmentException.class)
	public ResponseEntity<APIErrorResponse> handleIllegalException(IllegalDepartmentException ex){
		APIErrorResponse apiErrorResponse = new APIErrorResponse();
		apiErrorResponse.setStatusCode(HttpStatus.BAD_REQUEST.value());
		apiErrorResponse.setMessage(ex.getMessage());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
				             .header("error info", "The Department NOT FOUND")
				             .body(apiErrorResponse);
		
	}
	
	
	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        
		
//		take an map to store all errors
		Map<String, String> errors = new HashMap<>();
	    // collect all validation errors
		 ex.getBindingResult()
		   .getAllErrors()
		   .forEach(error -> {
			   
			   // getting the key value (feild value)
		        String fieldName = ((FieldError)error).getField();
		        
		        // getting the value (message)
		        String message = error.getDefaultMessage();
		        
		        // putting into map
		        errors.put(fieldName, message);
		    });

	    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	            .header("error info", "Please Enter valid data!")
	            .body(errors);
	}

	
	
	
}
