package br.com.alves.thaynara.was.handler;

import br.com.alves.thaynara.was.exception.*;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;

@ControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ExceptionDetails> handlerDuplicateResourceException(DuplicateResourceException dre){
        return new ResponseEntity<>(ExceptionDetails.builder().title("Duplicate Resource Exception, " +
                "check the documentation").status(HttpStatus.CONFLICT.value()).details(dre.getMessage())
                .developerMessage(dre.getClass().getName()).timestamp(LocalDateTime.now()).build(),HttpStatus.CONFLICT);
    };

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ExceptionDetails> handlerDataIntegrityViolationException(DataIntegrityViolationException dive){
        return new ResponseEntity<>(ExceptionDetails.builder().title("Data Integrity Violation Exception," +
                " check the documentation").status(HttpStatus.CONFLICT.value()).details(dive.getMessage())
                .developerMessage(dive.getClass().getName()).timestamp(LocalDateTime.now()).build(),HttpStatus.CONFLICT);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionDetails> handlerResourceNotFoundException(ResourceNotFoundException rnfe){
        return new ResponseEntity<>(ExceptionDetails.builder().title("Resource Not Found Exception," +
                        " check the documentation").status(HttpStatus.NOT_FOUND.value()).details(rnfe.getMessage())
                .developerMessage(rnfe.getClass().getName()).timestamp(LocalDateTime.now()).build(),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ExceptionDetails> handlerMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException matme){
        return new ResponseEntity<>(ExceptionDetails.builder().title("Method Argument Type Mismatch Exception," +
                        " check the documentation").status(HttpStatus.BAD_REQUEST.value()).details(matme.getMessage())
                .developerMessage(matme.getClass().getName()).timestamp(LocalDateTime.now()).build(),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ExceptionDetails> handlerHttpMessageNotReadableException (HttpMessageNotReadableException hmnre){
        return new ResponseEntity<>(ExceptionDetails.builder().title("Http Message Not Readable Exception," +
                        " check the documentation").status(HttpStatus.BAD_REQUEST.value()).details(hmnre.getMessage())
                .developerMessage(hmnre.getClass().getName()).timestamp(LocalDateTime.now()).build(),HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ExceptionDetails> handlerBadRequestException (BadRequestException bre){
        return new ResponseEntity<>(ExceptionDetails.builder().title("Bad Request Exception," +
                        " check the documentation").status(HttpStatus.BAD_REQUEST.value()).details(bre.getMessage())
                .developerMessage(bre.getClass().getName()).timestamp(LocalDateTime.now()).build(),HttpStatus.BAD_REQUEST);
    }

}
