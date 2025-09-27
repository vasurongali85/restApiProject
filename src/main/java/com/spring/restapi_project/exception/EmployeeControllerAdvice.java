package com.spring.restapi_project.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.spring.restapi_project.models.APIErrorResponse;

@RestControllerAdvice
public class EmployeeControllerAdvice {
	@ExceptionHandler(EmpNotFoundException.class)
	public ResponseEntity<APIErrorResponse> EmpnotfoundHandling(EmpNotFoundException ex){
		APIErrorResponse apiErrorResponse  = new APIErrorResponse();
		apiErrorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		apiErrorResponse.setMessage(ex.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				             .header("error info", "Employee not found exception..")
				             .body(apiErrorResponse);
	}
	@ExceptionHandler(IllegalDeptArgumentException.class)
	public ResponseEntity<APIErrorResponse> DeptErrorHandeling(IllegalDeptArgumentException ie){
		APIErrorResponse apiErrorResponse= new APIErrorResponse();
		apiErrorResponse.setStatuscode(HttpStatus.NOT_FOUND.value());
		apiErrorResponse.setDateTime(LocalDateTime.now());
		apiErrorResponse.setMessage(ie.getMessage());
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				             .header("error info", "Employee not found exception..")
				             .body(apiErrorResponse);
	}
}
