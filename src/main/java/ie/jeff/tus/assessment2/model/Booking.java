package ie.jeff.tus.assessment2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Duration;
import java.time.LocalDateTime;

@Entity
@Getter
public class Booking {

    private final Duration duration = Duration.ofHours(2);

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private int numberOfGuests;

    @NotNull
    private LocalDateTime bookingStart;

    @NotNull
    private LocalDateTime bookingEnd;

    @ManyToOne(optional = false)
    @JoinColumn(name = "table_id")
    private RestaurantTable table;

    public Booking() {

    }

    public Booking(final Long id, final int numberOfGuests, final @org.jetbrains.annotations.NotNull LocalDateTime bookingStart) {
        this.id = id;
        this.numberOfGuests = numberOfGuests;
        this.bookingStart = bookingStart;
        bookingEnd = bookingStart.plus(duration);
    }
}
