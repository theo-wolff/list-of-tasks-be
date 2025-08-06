package com.wolfftheo.demo.Exceptions;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
@Component
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {



    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<Error> handleTaskNotFoundException(TaskNotFoundException ex) {
        Error error = new Error(ErrorEnum.TASK_NOT_FOUND, ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(TaskAlreadyCreatedException.class)
    public ResponseEntity<Error> handleTaskAlreadyFoundException(TaskAlreadyCreatedException ex) {
        Error error = new Error(ErrorEnum.TASK_NOT_FOUND, ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }
    
}
