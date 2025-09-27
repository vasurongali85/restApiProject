package com.spring.restapi_project.models;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class APIErrorResponse {
  int statuscode;
  LocalDateTime dateTime;
  String message;
  
  
}
