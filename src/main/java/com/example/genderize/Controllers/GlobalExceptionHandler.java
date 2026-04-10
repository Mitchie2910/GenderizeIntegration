package com.example.genderize.Controllers;

import com.example.genderize.Dtos.ErrorDto;
import com.example.genderize.Exceptions.NoPredictionException;
import com.example.genderize.Exceptions.UpstreamException;
import jakarta.validation.ConstraintViolationException;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.TypeMismatchException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletionException;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    Logger LOGGER = LoggerFactory.getLogger(GlobalExceptionHandler.class);



    // Error handling for non-string name validation failure
    @Override
    protected @Nullable ResponseEntity<Object> handleTypeMismatch(TypeMismatchException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        LOGGER.error("TYPE MISMATCH OCCURED");
        ErrorDto errorDto = ErrorDto.builder()
                .message("Input name cannot be processed")
                .build();
        return ResponseEntity
                .status(422)
                .body(errorDto);
    }

    // Error handling vor missing parameter exception
    @Override
    protected @Nullable ResponseEntity<Object> handleMissingServletRequestParameter(MissingServletRequestParameterException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        LOGGER.error("INPUT PARAMETER MISSING");
        ErrorDto errorDto = ErrorDto.builder()
                .message("Input parameter is missing")
                .build();
        return ResponseEntity
                .status(400)
                .body(errorDto);
    }

    // Error handling for errors thrown within the async block
    @ExceptionHandler(value = CompletionException.class)
    public ResponseEntity<ErrorDto> handleCompletionStageExceptions(CompletionException e) {
        Throwable t = e.getCause();

        // Error handling for NoPredictionException
        if (t instanceof NoPredictionException np) {
            ErrorDto errorDto = ErrorDto.builder()
                    .message(np.getMessage())
                    .build();
            return ResponseEntity
                    .status(400)
                    .body(errorDto);
        }

        // Error handling for failure of Genderize API
        else if (t instanceof UpstreamException ue) {
            ErrorDto errorDto = ErrorDto.builder()
                    .message(ue.getMessage())
                    .build();
            return ResponseEntity
                    .status(500)
                    .body(errorDto);
        }

        else {
            // Error handling for whatever failure that would pop up
            ErrorDto errorDto = ErrorDto.builder()
                    .message(t.getMessage())
                    .build();
            return  ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(errorDto);
        }
    }

    @ExceptionHandler(NoPredictionException.class)
    public ResponseEntity<ErrorDto> handleNoPredictionException(NoPredictionException e){
        LOGGER.error("NO PREDICTION ERROR");
        ErrorDto error = ErrorDto.builder()
                .message(e.getMessage())
                .build();

        return ResponseEntity
                .status(400)
                .body(error);
    }

    // Error Handling for Request Parameter
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorDto> handle(ConstraintViolationException ex) {

        var violation = ex.getConstraintViolations().iterator().next();

        String message = violation.getMessage();

        HttpStatus status;

        if (message.contains("blank")) {
            LOGGER.error("BLANK INPUT ERROR");
            status = HttpStatus.valueOf(400);
        } else if (message.contains("letters")) {
            LOGGER.error("INVALID INPUT ERROR");
            status = HttpStatus.valueOf(422);
        } else {
            LOGGER.error("ANONYMOUS INPUT ERROR");
            status = HttpStatus.BAD_REQUEST;
        }

        ErrorDto error = ErrorDto.builder()
                .message(message)
                .build();

        return ResponseEntity
                .status(status)
                .body(error);
    }

}
