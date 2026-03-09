package ie.jeff.tus.assessment2.controllers;

import ie.jeff.tus.assessment2.dtos.BookingResponseDto;
import ie.jeff.tus.assessment2.dtos.RestaurantResponseDto;
import ie.jeff.tus.assessment2.dtos.RestaurantRequestDto;
import ie.jeff.tus.assessment2.dtos.RestaurantTableDto;
import ie.jeff.tus.assessment2.services.RestaurantService;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    private final RestaurantService restaurantService;

    @Autowired
    public RestaurantController(final @NotNull RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    @GetMapping
    public ResponseEntity<@NotNull List<RestaurantResponseDto>> getAllRestaurants() {
        return ResponseEntity.ok(restaurantService.getAllRestaurants());
    }

    @GetMapping("/{id}")
    public ResponseEntity<@NotNull RestaurantResponseDto> getRestaurantById(final @NotNull @PathVariable Long id) {
        final RestaurantResponseDto restaurant = restaurantService.getRestaurantById(id);
        return ResponseEntity.ok(restaurant);
    }

    @GetMapping("/{restaurantId}/tables")
    public ResponseEntity<@NotNull List<RestaurantTableDto>> getAllRestaurantTables(final @NotNull @PathVariable Long restaurantId) {

        final List<RestaurantTableDto> tableDtos = restaurantService.getTables(restaurantId);

        return ResponseEntity.ok(tableDtos);
    }

    @GetMapping("/{restaurantId}/bookings")
    public ResponseEntity<@NotNull List<BookingResponseDto>> getAllRestaurantBookings(final @NotNull @PathVariable Long restaurantId) {

        final List<BookingResponseDto> bookingDtos = restaurantService.getBookings(restaurantId);

        return ResponseEntity.ok(bookingDtos);
    }

    @PostMapping
    public ResponseEntity<@NotNull RestaurantResponseDto> createRestaurant(final @NotNull @RequestBody RestaurantRequestDto restaurantRequestDto) {
        return new ResponseEntity<>(restaurantService.create(restaurantRequestDto), HttpStatus.CREATED);
    }

    @PostMapping("/{restaurantId}/tables")
    public ResponseEntity<@NotNull RestaurantTableDto> createTable(final @NotNull @PathVariable Long restaurantId, final @NotNull @RequestBody RestaurantTableDto restaurantTableDto) {
        return new ResponseEntity<>(restaurantService.createTable(restaurantId, restaurantTableDto), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<@NotNull Void> deleteRestaurantById(final @NotNull @PathVariable Long id) {
        System.err.println("deleteRestaurantById: " + id);
        restaurantService.deleteRestaurantById(id);
        return ResponseEntity.noContent().build();
    }

}
