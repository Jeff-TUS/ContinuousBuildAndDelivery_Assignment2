package ie.jeff.tus.assessment2.services;

import ie.jeff.tus.assessment2.dtos.BookingResponseDto;
import ie.jeff.tus.assessment2.model.Booking;
import org.jetbrains.annotations.NotNull;

public class BookingMapper {

    public static BookingResponseDto toDto(final @NotNull Booking booking) {
        final BookingResponseDto result = BookingResponseDto.builder()
                .id(booking.getId())
                .bookingStart(booking.getBookingStart())
                .bookingEnd(booking.getBookingEnd())
                .numberOfGuests(booking.getNumberOfGuests())
                .build();

        return result;
    }
}
