package com.sathya.restapi.employeeapp.aspects;


import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {
	
	
	 // Log before every method in EmployeeController
    @Before("execution(* com.sathya.restapi.Employee.controller.EmployeeController.*(..))")
    public void logBefore(JoinPoint joinPoint) {
        System.out.println(" Calling: " + joinPoint.getSignature().toShortString());
    }

}







