package ie.jeff.tus.assessment2.dtos;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalTime;

@Builder
@Getter
public class RestaurantResponseDto {

    private Long id;

    private String name;

    private LocalTime openingTime;

    private LocalTime closingTime;
}
