package com.bfhl.exception;

import com.bfhl.dto.BfhlResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Collections;

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handles IllegalArgumentException (e.g. null data field).
     * Returns HTTP 400 with is_success = false.
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<BfhlResponse> handleIllegalArgument(IllegalArgumentException ex) {
        BfhlResponse errorResponse = BfhlResponse.builder()
                .isSuccess(false)
                .userId("yuvraj_pandiya_05022005")
                .email("yuvrajpandiya231280@acropolis.in")
                .rollNumber("0827AL231155")
                .oddNumbers(Collections.emptyList())
                .evenNumbers(Collections.emptyList())
                .alphabets(Collections.emptyList())
                .specialCharacters(Collections.emptyList())
                .sum("0")
                .concatString("")
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    /**
     * Catches any unexpected exceptions so the API never returns a raw stack trace.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<BfhlResponse> handleGenericException(Exception ex) {
        BfhlResponse errorResponse = BfhlResponse.builder()
                .isSuccess(false)
                .userId("yuvraj_pandiya_05022005")
                .email("yuvrajpandiya231280@acropolis.in")
                .rollNumber("0827AL231155")
                .oddNumbers(Collections.emptyList())
                .evenNumbers(Collections.emptyList())
                .alphabets(Collections.emptyList())
                .specialCharacters(Collections.emptyList())
                .sum("0")
                .concatString("")
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}
