package com.backend.demo.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;

import java.net.URI;

@ExtendWith(MockitoExtension.class)
class ExceptionTests {

    @Mock
    private HttpServletRequest request;

    @Test
    void testNotFoundException() {
        NotFoundException ex = new NotFoundException("Not Found Message");
        Assertions.assertEquals("Not Found Message", ex.getMessage());
    }

    @Test
    void testGlobalExceptionHandler() {
        GlobalExceptionHandler handler = new GlobalExceptionHandler();
        NotFoundException ex = new NotFoundException("Item missing");

        Mockito.when(request.getRequestURI()).thenReturn("/api/test");

        ProblemDetail problem = handler.handleNotFoundException(ex, request);

        Assertions.assertEquals(HttpStatus.NOT_FOUND.value(), problem.getStatus());
        Assertions.assertEquals("Resource not found", problem.getTitle());
        Assertions.assertEquals("Item missing", problem.getDetail());
        Assertions.assertEquals(URI.create("/api/test"), problem.getInstance());
        Assertions.assertEquals(URI.create("/errors/not-found"), problem.getType());
    }
}