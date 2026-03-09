package ie.jeff.tus.assessment2.services;

import ie.jeff.tus.assessment2.dtos.RestaurantTableDto;
import ie.jeff.tus.assessment2.model.RestaurantTable;
import org.jetbrains.annotations.NotNull;

public class RestaurantTableMapper {

    public static RestaurantTableDto toDto(final @NotNull RestaurantTable table) {
        return RestaurantTableDto.builder()
                .id(table.getId())
                .name(table.getName())
                .capacity(table.getCapacity())
                .build();
    }
}