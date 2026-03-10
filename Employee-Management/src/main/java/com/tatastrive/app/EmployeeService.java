package com.tatastrive.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class EmployeeService {
	 @Autowired
	    private EmployeeRepository employeeRepository;
	 public String deleteCustomer(Integer id) {
	        employeeRepository.deleteById(id);
	        return "Employee with id: " + id + " was deleted";
	    }
	
}
