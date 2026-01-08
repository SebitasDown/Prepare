package com.preparation.demo.infrastructure.in.web.exception;

import com.preparation.demo.application.exception.AlreadyExist;
import com.preparation.demo.application.exception.BussisnessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import jakarta.servlet.http.HttpServletRequest;

import java.net.URI;
import java.time.Instant;

@RestController
public class GlobalExceptionHandler {

    @ExceptionHandler(BussisnessException.class)
    public ProblemDetail handleBusinessException (BussisnessException e, HttpServletRequest request){
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
        problemDetail.setTitle("Busissness Error");
        problemDetail.setType(URI.create("http://preparation.com/errors/busissness-error"));
        problemDetail.setProperty("timestamp", Instant.now());
        return problemDetail;
    }

    @ExceptionHandler(AlreadyExist.class)
    public ProblemDetail handleAlreadyExist (AlreadyExist e){
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
            problemDetail.setTitle("Already exist");
            problemDetail.setType(URI.create("http://preparation.com/errors/already-exist"));
            problemDetail.setProperty("timestamp", Instant.now());
            return problemDetail;

    }
}
