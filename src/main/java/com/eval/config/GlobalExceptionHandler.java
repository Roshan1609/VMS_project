package com.eval.config;

import com.eval.exception.ResourceNotFoundException;
import com.eval.util.ResourceUtil;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.View;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
@AllArgsConstructor
public class GlobalExceptionHandler {
    private final View error;
    private final ResourceUtil resourceUtil;

    @ExceptionHandler(value = ResourceNotFoundException.class)
    public ResponseEntity<ResourceUtil> handleResourceNotFoundException(ResourceNotFoundException e){

        resourceUtil.setMessage(e.getMessage());
        return ResponseEntity
                .badRequest()
                .body(resourceUtil);
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e, Principal principal)
    {
        BindingResult bindingResult=e.getBindingResult();
        List<FieldError> error=bindingResult.getFieldErrors();
        Map<String,String> map=new HashMap<>();
        for(FieldError errors: error)
        {
            map.put(errors.getField(),errors.getDefaultMessage());
        }
        return ResponseEntity
                .badRequest()
                .body(map);
    }
}
