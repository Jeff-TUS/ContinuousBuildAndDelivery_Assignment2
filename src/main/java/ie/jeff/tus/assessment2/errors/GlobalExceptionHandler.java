package ie.jeff.tus.assessment2.errors;

import jakarta.servlet.http.HttpServletRequest;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RestaurantAppException.class)
    public ResponseEntity<@NotNull ErrorResponse> handleRestaurantException(
            final @NotNull RestaurantAppException ex,
            final @NotNull HttpServletRequest request) {

        ErrorResponse response = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(ex.getStatus().value())
                .error(ex.getStatus().name())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(ex.getStatus()).body(response);
    }

    /**
     * Generic fallback for unexpected exceptions - probably a bug or a server error
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<@NotNull ErrorResponse> handleGenericException(final @NotNull Exception ex,
                                                                         final @NotNull HttpServletRequest request) {

        final ErrorResponse response = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(500)
                .error("INTERNAL_SERVER_ERROR")
                .message("Unexpected error occurred: " + ex.getMessage())
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.internalServerError().body(response);
    }
}