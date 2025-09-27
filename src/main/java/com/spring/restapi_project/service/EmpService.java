package com.spring.restapi_project.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.restapi_project.exception.EmpNotFoundException;
import com.spring.restapi_project.models.Employee;
import com.spring.restapi_project.repository.EmpRepository;
@Service
public class EmpService {
	@Autowired
	EmpRepository empRepository;
	public Employee saveEmpData(Employee employee) {

        return empRepository.save(employee);
    }
	
	public List<Employee> getAllEmployees() {
		List<Employee> employees=empRepository.findAll();
				return employees;
	}

	public Employee updateEmployee(Long id, Employee newEmployee) {
		Employee existingEmployee=empRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with id " + id));
//		      employee.setId(existingEmployee.getId());
		existingEmployee.setName(newEmployee.getName());
		existingEmployee.setDept(newEmployee.getDept());
		existingEmployee.setSalary(newEmployee.getSalary());
		existingEmployee.setGender(newEmployee.getGender());
		
		return empRepository.save(existingEmployee);
	}

	public Employee getEmployeeById(long id) {
	
		Optional<Employee> optionalEmp=empRepository.findById(id);
		
		return optionalEmp.orElseThrow(()-> new EmpNotFoundException("Employee not found with id " + id));
	}

	public void deleteEmployeeById(long id) {
		if(empRepository.existsById(id)) {
			empRepository.deleteById(id);
		}
		else {
			throw new RuntimeException("Employee not found with id " + id);
		}
	}

	public Employee partiallyUpdateEmployeeById(Long id, Map<String, Object> updateEmployeeDetails) {
		                  Optional<Employee> optionalEmp=empRepository.findById(id);
		                Employee existingEmp=  optionalEmp.orElseThrow(()->new RuntimeException( "Emp not found with"+id));
		                  updateEmployeeDetails.forEach((k,v)->{
		                	  switch (k) {
							case "name": existingEmp.setName((String)v);
							             break;
							case "dept": existingEmp.setDept((String)v);
				             break;
							case "salary": existingEmp.setSalary((Double)v);
				             break;
							case "gender": existingEmp.setGender((String)v);
				             break;
							default:
								throw new IllegalArgumentException("Unexpected value: " + k);
							}
		                	  
		                  });
		                  return empRepository.save(existingEmp);
	}

	public List<Employee> saveBulkEmployee(List<Employee> employees) {
		             List<Employee> savedEmployees=  empRepository.saveAll(employees);
		return savedEmployees;
	}

	public Long empCount() {
	               Long empCount=empRepository.count();    
		return empCount;
	}

	public void deleteAllEmployees() {
		    empRepository.deleteAll();
		
	}



}