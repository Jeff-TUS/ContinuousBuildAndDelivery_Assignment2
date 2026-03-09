package ie.jeff.tus.assessment2.errors;

import org.jetbrains.annotations.NotNull;
import org.springframework.http.HttpStatus;

public class RestaurantNotFoundException extends RestaurantAppException {

    public RestaurantNotFoundException(final @NotNull Long id) {
        super("Restaurant with id " + id + " not found", HttpStatus.NOT_FOUND);
    }
}