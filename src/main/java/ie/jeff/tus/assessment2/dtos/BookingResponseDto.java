package ie.jeff.tus.assessment2.dtos;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Builder
@Getter
public class BookingResponseDto {

    private Long id;

    private int numberOfGuests;

    private LocalDateTime bookingStart;

    private LocalDateTime bookingEnd;
}
