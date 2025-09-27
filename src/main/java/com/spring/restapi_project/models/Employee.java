package com.spring.restapi_project.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//@Getter
//@Setter
//@ToString
//@AllArgsConstructor
//@NoArgsConstructor
//@EqualsAndHashCode
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
//@Table(name="Tcs_Employee_Table")
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;
//	@Column(name="Emp_Name")
	private String name;
	
	private String dept;
	private double salary;
	private String gender;
	
}
