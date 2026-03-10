package com.tatastrive.app;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/app/employee")
public class EmployeeController {
	@Autowired
	EmployeeRepository empRepo;
	
	@GetMapping("/all")
	public List<Employee> showDetails(){
		return this.empRepo.findAll();
	}
	
	@PostMapping("/add")
	public Employee createEmployee(@RequestBody Employee emp) {
		return this.empRepo.save(emp);
	}
	 @DeleteMapping("/{id}")
	    public String deleteCustomer(@PathVariable Integer id)
	    {
		 EmployeeService employeeService = new EmployeeService();
		 employeeService.deleteCustomer(id);
	    	return "customer deleted"+id;
	    }
	
}
