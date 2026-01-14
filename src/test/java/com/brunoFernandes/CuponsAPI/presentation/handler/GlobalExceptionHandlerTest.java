package com.brunoFernandes.CuponsAPI.presentation.handler;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.mock.http.client.MockClientHttpRequest;

import java.net.URI;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("GlobalExceptionHandler Tests")
class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler exceptionHandler;

    @BeforeEach
    void setUp() {
        exceptionHandler = new GlobalExceptionHandler();
    }

    @Nested
    @DisplayName("handleGeneric method tests")
    class HandleGenericTests {

        @Test
        @DisplayName("Should return ProblemDetail with INTERNAL_SERVER_ERROR status")
        void shouldReturnProblemDetailWithInternalServerError() {
            Exception exception = new Exception("Test exception");
            MockClientHttpRequest request = new MockClientHttpRequest();
            request.setURI(URI.create("http://localhost/api/test"));

            ProblemDetail problemDetail = exceptionHandler.handleGeneric(exception, request);

            assertNotNull(problemDetail);
            assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), problemDetail.getStatus());
        }

        @Test
        @DisplayName("Should return ProblemDetail with correct title")
        void shouldReturnProblemDetailWithCorrectTitle() {
            Exception exception = new Exception("Test exception");
            MockClientHttpRequest request = new MockClientHttpRequest();

            ProblemDetail problemDetail = exceptionHandler.handleGeneric(exception, request);

            assertEquals("Internal Server Error", problemDetail.getTitle());
        }

        @Test
        @DisplayName("Should return ProblemDetail with correct detail message")
        void shouldReturnProblemDetailWithCorrectDetail() {
            Exception exception = new Exception("Test exception");
            MockClientHttpRequest request = new MockClientHttpRequest();

            ProblemDetail problemDetail = exceptionHandler.handleGeneric(exception, request);

            assertEquals("Internal Server Error, inform to IT support team!", problemDetail.getDetail());
        }

        @Test
        @DisplayName("Should return ProblemDetail with timestamp property")
        void shouldReturnProblemDetailWithTimestamp() {
            Exception exception = new Exception("Test exception");
            MockClientHttpRequest request = new MockClientHttpRequest();
            Instant beforeCall = Instant.now();

            ProblemDetail problemDetail = exceptionHandler.handleGeneric(exception, request);

            Instant afterCall = Instant.now();
            assertNotNull(problemDetail.getProperties());
            assertNotNull(problemDetail.getProperties().get("timestamp"));

            Object timestamp = problemDetail.getProperties().get("timestamp");
            assertTrue(timestamp instanceof Instant);

            Instant problemTimestamp = (Instant) timestamp;
            assertTrue(problemTimestamp.compareTo(beforeCall) >= 0);
            assertTrue(problemTimestamp.compareTo(afterCall) <= 0);
        }

        @Test
        @DisplayName("Should handle RuntimeException")
        void shouldHandleRuntimeException() {
            RuntimeException exception = new RuntimeException("Runtime exception");
            MockClientHttpRequest request = new MockClientHttpRequest();

            ProblemDetail problemDetail = exceptionHandler.handleGeneric(exception, request);

            assertNotNull(problemDetail);
            assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), problemDetail.getStatus());
        }

        @Test
        @DisplayName("Should handle NullPointerException")
        void shouldHandleNullPointerException() {
            NullPointerException exception = new NullPointerException("Null pointer");
            MockClientHttpRequest request = new MockClientHttpRequest();

            ProblemDetail problemDetail = exceptionHandler.handleGeneric(exception, request);

            assertNotNull(problemDetail);
            assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), problemDetail.getStatus());
        }

        @Test
        @DisplayName("Should handle IllegalArgumentException")
        void shouldHandleIllegalArgumentException() {
            IllegalArgumentException exception = new IllegalArgumentException("Illegal argument");
            MockClientHttpRequest request = new MockClientHttpRequest();

            ProblemDetail problemDetail = exceptionHandler.handleGeneric(exception, request);

            assertNotNull(problemDetail);
            assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), problemDetail.getStatus());
        }

        @Test
        @DisplayName("Should handle exception with null message")
        void shouldHandleExceptionWithNullMessage() {
            Exception exception = new Exception((String) null);
            MockClientHttpRequest request = new MockClientHttpRequest();

            ProblemDetail problemDetail = exceptionHandler.handleGeneric(exception, request);

            assertNotNull(problemDetail);
            assertEquals(HttpStatus.INTERNAL_SERVER_ERROR.value(), problemDetail.getStatus());
            assertEquals("Internal Server Error, inform to IT support team!", problemDetail.getDetail());
        }

        @Test
        @DisplayName("Should handle exception with empty message")
        void shouldHandleExceptionWithEmptyMessage() {
            Exception exception = new Exception("");
            MockClientHttpRequest request = new MockClientHttpRequest();

            ProblemDetail problemDetail = exceptionHandler.handleGeneric(exception, request);

            assertNotNull(problemDetail);
            assertEquals("Internal Server Error, inform to IT support team!", problemDetail.getDetail());
        }
    }

    @Nested
    @DisplayName("ProblemDetail structure tests")
    class ProblemDetailStructureTests {

        @Test
        @DisplayName("Should return ProblemDetail with all required fields")
        void shouldReturnProblemDetailWithAllRequiredFields() {
            Exception exception = new Exception("Test");
            MockClientHttpRequest request = new MockClientHttpRequest();

            ProblemDetail problemDetail = exceptionHandler.handleGeneric(exception, request);

            assertNotNull(problemDetail.getStatus());
            assertNotNull(problemDetail.getTitle());
            assertNotNull(problemDetail.getDetail());
            assertNotNull(problemDetail.getProperties());
            assertTrue(problemDetail.getProperties().containsKey("timestamp"));
        }
    }
}
