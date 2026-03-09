package ie.jeff.tus.assessment2.services;

import ie.jeff.tus.assessment2.dtos.RestaurantResponseDto;
import ie.jeff.tus.assessment2.model.Restaurant;
import org.jetbrains.annotations.NotNull;

public class RestaurantMapper {

    public static RestaurantResponseDto toDto(final @NotNull Restaurant restaurant) {
        return RestaurantResponseDto.builder()
                .id(restaurant.getId())
                .name(restaurant.getName())
                .openingTime(restaurant.getOpeningTime())
                .closingTime(restaurant.getClosingTime())
                .build();
    }
}