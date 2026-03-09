package ie.jeff.tus.assessment2.errors;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import org.springframework.http.HttpStatus;

@Getter
public class RestaurantAppException extends RuntimeException {

    private final HttpStatus status;

    public RestaurantAppException(final @NotNull String message, final @NotNull HttpStatus status) {
        super(message);
        this.status = status;
    }
}