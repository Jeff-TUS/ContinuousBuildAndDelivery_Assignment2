package ie.jeff.tus.assessment2.errors;

import org.jetbrains.annotations.NotNull;
import org.springframework.http.HttpStatus;

public class BusinessLogicConstraintViolationException extends RestaurantAppException {

    public BusinessLogicConstraintViolationException(final @NotNull String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
