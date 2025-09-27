package com.Sathya.RestApi.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Sathya.RestApi.Exception.EmployeeNotFoundException;
import com.Sathya.RestApi.Models.Employee;
import com.Sathya.RestApi.Respository.EmployeeRepository;

@Service
public class EmployeeService {

	
	 @Autowired
	  private EmployeeRepository employeeRepository;

	 public Employee saveEmployeeData(Employee employee) {
		  
		// Validate department
	        if (!employee.getDept().equalsIgnoreCase("HR") &&
	            !employee.getDept().equalsIgnoreCase("Developer") &&
	            !employee.getDept().equalsIgnoreCase("Tester")) {
	            throw new RuntimeException("Department is not valid");
	        }

	        // Validate name starts with capital
	        if (!Character.isUpperCase(employee.getName().charAt(0))) {
	            throw new RuntimeException("Name must start with a capital letter");
	        }

	        double baseSalary = employee.getSalary();

	        // Apply PF (5%), Tax (20%), Bonus (30%)
	        double pf = baseSalary * 0.05;
	        double tax = baseSalary * 0.20;
	        double bonus = baseSalary * 0.30;

	        // Final salary calculation
	        double finalSalary = baseSalary + bonus - pf - tax;

	        // Update salary field directly
	        employee.setSalary(finalSalary);

	        return employeeRepository.save(employee);


}
	 
	     public List<Employee> getallEmployee() {
		 List<Employee> employees = employeeRepository.findAll();
		 return employees;
		 
	 }
	     
	     public Employee getEmployeeById(Long id ) {
	    	 
	    	 Optional<Employee>optionalEmp= employeeRepository.findById(id);
	    	 
	    	 return optionalEmp.orElseThrow(() -> new EmployeeNotFoundException("Employee with ID " + id + " is not present"));
	    	 
	     }
	     
	     
	     public void deleteEmployeeById(Long id) {
	    	 
	    	 if(employeeRepository.existsById(id))
	    			 {
	    		    employeeRepository.deleteById(id);;
	    			 }
			
	    	 else {
	    		 throw new RuntimeException("Employee with ID " + id + " is not present");
	    	 }
		}

	     public Employee updateEmployee(Long id, Employee updatedEmployeeData) {

	    	    Optional<Employee> optionalEmployee = employeeRepository.findById(id);

	    	    Employee existingEmployee = optionalEmployee.orElseThrow(() -> new EmployeeNotFoundException("Employee not found with ID: " + id));

	    	    // Update fields
	    	    existingEmployee.setName(updatedEmployeeData.getName());
	    	    existingEmployee.setGender(updatedEmployeeData.getGender());
	    	    existingEmployee.setDept(updatedEmployeeData.getDept());

	    	    // Recalculate salary logic
	    	    double baseSalary = updatedEmployeeData.getSalary();

	    	    double pf = baseSalary * 0.05;
	    	    double tax = baseSalary * 0.20;
	    	    double bonus = baseSalary * 0.30;

	    	    double finalSalary = baseSalary + bonus - pf - tax;

	    	    existingEmployee.setSalary(finalSalary);

	    	    return employeeRepository.save(existingEmployee);
	    	}
	     
	     public Employee updateSpecificData(Long id, Map<String, Object> updates) {

	    	    Employee existingEmp = employeeRepository.findById(id)
	    	        .orElseThrow(() -> new EmployeeNotFoundException("Emp ID not found, want to add"));

	    	    updates.forEach((key, value) -> {
	    	        switch (key) {
	    	            case "name":
	    	                existingEmp.setName((String) value);
	    	                break;
	    	            case "dept":
	    	                existingEmp.setDept((String) value);
	    	                break;
	    	            case "gender":
	    	                existingEmp.setGender((String) value);
	    	                break;
	    	            case "salary":
	    	                double baseSalary = Double.parseDouble(value.toString());
	    	                double pf = baseSalary * 0.05;
	    	                double tax = baseSalary * 0.20;
	    	                double bonus = baseSalary * 0.30;
	    	                double finalSalary = baseSalary + bonus - pf - tax;
	    	                existingEmp.setSalary(finalSalary);
	    	                break;
	    	            default:
	    	                throw new IllegalArgumentException("Invalid field: " + key);
	    	        }
	    	    });

	    	    return employeeRepository.save(existingEmp);
	    	}
	     
	     public List<Employee> saveAllEmployees(List<Employee> emps) {
	         return employeeRepository.saveAll(emps);
	     }

	     public Long getEmployeeCount() {
	         return employeeRepository.count();
	     }

	     public void deleteAllEmployees() {
	         employeeRepository.deleteAll();
	     }
	 }

