package com.spring.restapi_project.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class EmpNotFoundException extends RuntimeException {
   public EmpNotFoundException(String msg) {
	   super(msg);
   }
}
