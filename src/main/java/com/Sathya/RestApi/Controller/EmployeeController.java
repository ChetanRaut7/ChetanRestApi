package com.Sathya.RestApi.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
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
import org.springframework.web.bind.annotation.RestController;

import com.Sathya.RestApi.Models.Employee;
import com.Sathya.RestApi.Service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	@GetMapping("/greet")
	public String greeting() {
		
		return "welcome To Rest Apis...";
	}
    @Autowired
    private EmployeeService employeeService;

//    @PostMapping("/saveEmployee")
//    public ResponseEntity<Employee> saveEmployee( @Valid @RequestBody Employee employee) {
//        Employee savedEmployee = employeeService.saveEmployeeData(employee);
//        return ResponseEntity.status(HttpStatus.CREATED)
//                .header("", "Data saved successfully")
//                .body(savedEmployee);
//    }
    
    
    @PostMapping
    public ResponseEntity<EntityModel<Employee>> saveEmployee(@RequestBody @Valid Employee employee) {

        //Save employee using service layer
        Employee savedEmployee = employeeService.saveEmployeeData(employee);

        // Wrap saved employee in EntityModel
        EntityModel<Employee> entityModel = EntityModel.of(savedEmployee);

        // Add HATEOAS links
        entityModel.add(WebMvcLinkBuilder.linkTo(
            WebMvcLinkBuilder.methodOn(EmployeeController.class).getEmployeeById(savedEmployee.getId()))
            .withSelfRel());

        entityModel.add(WebMvcLinkBuilder.linkTo(
        	    WebMvcLinkBuilder.methodOn(EmployeeController.class).getEmployee())
        	    .withRel("allEmployees"));
        
        
        entityModel.add(WebMvcLinkBuilder.linkTo(
            WebMvcLinkBuilder.methodOn(EmployeeController.class).deleteEmployeeById(savedEmployee.getId()))
            .withRel("delete"));

        entityModel.add(WebMvcLinkBuilder.linkTo(
            WebMvcLinkBuilder.methodOn(EmployeeController.class).updateEmployee(savedEmployee.getId(), savedEmployee))
            .withRel("put"));

        entityModel.add(WebMvcLinkBuilder.linkTo(
            WebMvcLinkBuilder.methodOn(EmployeeController.class).updateEmployeeSpecificData(savedEmployee.getId(), new HashMap<>()))
            .withRel("patch"));

        // Return response with CREATED status and HATEOAS body
        return ResponseEntity.status(HttpStatus.CREATED)
            .header("info", "Employee saved successfully")
            .body(entityModel);
    }
     
      @GetMapping("/getall")
      public ResponseEntity<List<Employee>>getEmployee()
      {
    	  List<Employee> employees= employeeService.getallEmployee();
		  return ResponseEntity.status(HttpStatus.OK)
				  .header("info", "data retrieve succesfull")
				  .body(employees);
      }
      
	@GetMapping("/{id}")
	
	public ResponseEntity<Employee> getEmployeeById(@PathVariable ("id") Long id){
		
		Employee employee = employeeService.getEmployeeById(id);
		
		return ResponseEntity.ok(employee);
		
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployeeById(@PathVariable Long id) {
	    employeeService.deleteEmployeeById(id);
	    return ResponseEntity.noContent().build(); // Returns 204 No Content
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee( @PathVariable Long id, 
			                                        @RequestBody Employee updatedEmployeeData) {

	    Employee updatedEmployee = employeeService.updateEmployee(id, updatedEmployeeData);
	    return ResponseEntity.status(HttpStatus.OK)
	            .header("msg", "Employee updated successfully")
	            .body(updatedEmployee);
	}
	
	
	@PatchMapping("/{id}")
	public ResponseEntity<Employee> updateEmployeeSpecificData(
	        @PathVariable("id") Long id,
	        @RequestBody Map<String, Object> updates) {

	    Employee updatedEmployee = employeeService.updateSpecificData(id, updates);

	    return ResponseEntity.status(HttpStatus.OK)
	            .header("info", "Data updated successfully")
	            .body(updatedEmployee);
	}
	
	
	@PostMapping("/bulk")
    public ResponseEntity<List<Employee>> saveAllEmployees(@RequestBody List<Employee> emps) {
        List<Employee> savedEmps = employeeService.saveAllEmployees(emps);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEmps);
    }

    @GetMapping("/count")
    public ResponseEntity<Long> getEmployeeCount() {
        Long count = employeeService.getEmployeeCount();
        return ResponseEntity.ok(count);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Void> deleteAllEmployees() {
        employeeService.deleteAllEmployees();
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}






