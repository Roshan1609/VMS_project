package com.vms.config;


import com.vms.exception.FileInvalidExtensionException;
import com.vms.exception.ResourceNotFoundException;
import com.vms.util.ResourceUtil;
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

import java.io.FileNotFoundException;
import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
@AllArgsConstructor
public class GlobalExceptionHandler {

    private final View error;
    private final ResourceUtil resourceUtil;
    private final Logger logger= LoggerFactory.getLogger(GlobalExceptionHandler.class);
    @ExceptionHandler(value = ResourceNotFoundException.class)
    public ResponseEntity<ResourceUtil> handleResourceNotFoundException(ResourceNotFoundException e){
        logger.error("Error in fetching user details {}", e.getMessage());
        resourceUtil.setMessage(e.getMessage());
        return ResponseEntity
                .badRequest()
                .body(resourceUtil);
    }

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e, Principal principal)
    {
        //resourceUtil.setMessage(e.getMessage());
        logger.warn("Validation failed for user {} ", principal.getName() );
        BindingResult bindingResult=e.getBindingResult();
        List<FieldError> error=bindingResult.getFieldErrors();
        Map<String,String> map=new HashMap<>();
        for(FieldError errors: error)
        {
            map.put(errors.getField(),errors.getDefaultMessage());
            logger.error("Field {} - message: {}", errors.getField(), errors.getDefaultMessage());

        }
        return ResponseEntity
                .badRequest()
                .body(map);
    }
    @ExceptionHandler(value = FileNotFoundException.class)
    public ResponseEntity<ResourceUtil> handleFileNotFoundException(FileNotFoundException e){
        resourceUtil.setMessage(e.getMessage());
        return ResponseEntity
                .badRequest()
                .body(resourceUtil);
    }
    @ExceptionHandler(value = FileInvalidExtensionException.class)
    public ResponseEntity<ResourceUtil> handleFileInvalidExtensionException(FileInvalidExtensionException e){
        resourceUtil.setMessage(e.getMessage());
        return ResponseEntity
                .badRequest()
                .body(resourceUtil);
    }
}
