package com.shikhar.musicstreaming.controllerAdvice;

import com.shikhar.musicstreaming.CustomException.EntityNotFound;
import com.shikhar.musicstreaming.CustomException.UnauthorizedException;
import com.shikhar.musicstreaming.CustomException.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFound.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ResponseEntity<Map<String, String>> handleEntityNotfoundException(EntityNotFound e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("msg", "Entity does not exist"));
    }

    @ExceptionHandler(ValidationException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    @ResponseBody
    public ResponseEntity<Map<String, String>> validationException(ValidationException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("msg", "Invalid data entered"));
    }

    @ExceptionHandler(UnauthorizedException.class)
    @ResponseStatus(code = HttpStatus.FORBIDDEN)
    @ResponseBody
    public ResponseEntity<Map<String, String>> handleEntityNotfoundException(UnauthorizedException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("msg", "Unauthorized access"));
    }
}
