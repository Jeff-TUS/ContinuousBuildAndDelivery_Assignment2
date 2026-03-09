package ie.jeff.tus.assessment2.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalTime;

@Builder
@Getter
@AllArgsConstructor
public class RestaurantRequestDto {

    private String name;

    private LocalTime openingTime;

    private LocalTime closingTime;
}
