package com.spring.restapi_project.controller;

import java.util.List;
import java.util.Map;

import org.apache.catalina.connector.Response;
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
import org.springframework.web.bind.annotation.RestController;
import com.spring.restapi_project.RestapiProjectApplication;
import com.spring.restapi_project.exception.IllegalDeptArgumentException;
import com.spring.restapi_project.models.Employee;
import com.spring.restapi_project.repository.EmpRepository;
import com.spring.restapi_project.service.EmpService;


@RestController
@RequestMapping("/api/v1/employees")
public class EmpController {

   

   
@Autowired
EmpService empService;


@PostMapping("/save")
public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee) {
	 String dept = employee.getDept();
   if (!(dept.equals("Hr") || dept.equals("Dev") || dept.equals("Tester"))) {
       throw new IllegalDeptArgumentException("Dept is not valid. Allowed: Hr, Dev, Tester");
   }

    Employee savedEmployee= empService.saveEmpData(employee);
    return ResponseEntity.status(HttpStatus.CREATED)
    		             .header("info", "Data saved succesfully")
    		             .body(savedEmployee);
}
	
	@GetMapping("/getAll")
	public ResponseEntity<List<Employee>> getEmployee(){
		 List<Employee> employees= empService.getAllEmployees() ;
		    return ResponseEntity.status(HttpStatus.OK)
		    		             .header("info", "Data Retrieved Successfully..")
		    		             .body(employees);
}
	
@GetMapping("/{id}")
public ResponseEntity<Employee> getEmpById(@PathVariable long id){
	Employee employee= empService.getEmployeeById(id);
	return ResponseEntity.status(HttpStatus.OK)
			             .header("info", "Data Retrieved Successful By Id...")
			             .body(employee);
}

@PutMapping("/{id}")
public ResponseEntity<Employee> updateEmp(@PathVariable Long id ,@RequestBody Employee newEmployee){
	Employee updatedEmployee=empService.updateEmployee(id,newEmployee);
	return ResponseEntity.status(HttpStatus.OK)
			             .header("info", "Updated Succesfully..")
			             .body(updatedEmployee);
}

@PatchMapping("/{id}")
public ResponseEntity<Employee> partiallyUpdateEmployee(@PathVariable("id") Long id, @RequestBody Map<String, Object> updateEmployeeDetails){
	Employee employee = empService.partiallyUpdateEmployeeById(id, updateEmployeeDetails);
	return ResponseEntity.status(HttpStatus.OK)
						 .header("info", "Data partially updated successfully")
						 .body(employee);
	
}

@DeleteMapping("/{id}")
public ResponseEntity<Void>deleteById(@PathVariable long id){
	empService.deleteEmployeeById(id);
	return ResponseEntity.noContent().build();
}
@PostMapping("/bulk")
public ResponseEntity<List<Employee>> saveEmp(@RequestBody List<Employee> employees){
	      List<Employee> saveEmployees=empService.saveBulkEmployee(employees);
	      return ResponseEntity.status(HttpStatus.CREATED)
	    		               .header("info", "Save all Employees Successfull..")
	    		               .body(saveEmployees);
}
@GetMapping("/count")
public ResponseEntity<Long> getCount(){
 Long NoOfEmployees=	empService.empCount();
 return ResponseEntity.status(HttpStatus.OK)
		              .header("info", "Count")
		              .body(NoOfEmployees);
}
@DeleteMapping("/deleteAll")
public ResponseEntity<Void> deleteAllEmp(){
	empService.deleteAllEmployees();
	return ResponseEntity.noContent().build();
	
}
}
