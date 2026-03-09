package ie.jeff.tus.assessment2.services;

import ie.jeff.tus.assessment2.dtos.BookingResponseDto;
import ie.jeff.tus.assessment2.dtos.RestaurantResponseDto;
import ie.jeff.tus.assessment2.dtos.RestaurantRequestDto;
import ie.jeff.tus.assessment2.dtos.RestaurantTableDto;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface RestaurantService {

    List<RestaurantResponseDto> getAllRestaurants();

    RestaurantResponseDto getRestaurantById(Long id);

    List<RestaurantTableDto> getTables(Long restaurantId);

    RestaurantResponseDto create(RestaurantRequestDto restaurantRequestDto);

    void deleteRestaurantById(Long id);

    RestaurantTableDto createTable(Long restaurantId, RestaurantTableDto restaurantTableDto);

    List<BookingResponseDto> getBookings(@NotNull Long restaurantId);
}
