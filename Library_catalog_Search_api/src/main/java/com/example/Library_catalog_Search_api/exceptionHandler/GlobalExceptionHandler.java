package com.example.Library_catalog_Search_api.exceptionHandler;

import com.example.Library_catalog_Search_api.Exception.DuplicateValueException;
import com.example.Library_catalog_Search_api.Exception.InvalidRequestException;
import com.example.Library_catalog_Search_api.Exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> HandelValidation(MethodArgumentNotValidException ex){
      Map<String,String> fieldErrors=new HashMap<>();
      ex.getBindingResult().getFieldErrors().forEach(
              el->fieldErrors.put(el.getField(),el.getDefaultMessage())
      );


      Map<String,Object> map=new HashMap<>();

      map.put("status",400);
      map.put("timeStamp", LocalDateTime.now());
      map.put("fieldErrors",fieldErrors);

      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(map);
    }


    @ExceptionHandler(DuplicateValueException.class)
    public ResponseEntity<Map<String,Object>> handelDuplicate(DuplicateValueException ex){
        Map<String,Object> map=new HashMap<>();

                map.put("status",409);
        map.put("timeStamp",LocalDateTime.now());
        map.put("message",ex.getMessage());


        return ResponseEntity.status(HttpStatus.CONFLICT).body(map);
    }


    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<Map<String,Object>> resourceNotAvailable(ResourceNotFoundException ex){
        Map<String,Object> map=new HashMap<>();

        map.put("status",404);
        map.put("timeStamp",LocalDateTime.now());
        map.put("message",ex.getMessage());


        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
    }


    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<Map<String,Object>> handelDuplicate(InvalidRequestException ex){
        Map<String,Object> map=new HashMap<>();

        map.put("status",400);
        map.put("timeStamp",LocalDateTime.now());
        map.put("message",ex.getMessage());


        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(map);
    }
}
