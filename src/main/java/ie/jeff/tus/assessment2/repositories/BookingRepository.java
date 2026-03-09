package ie.jeff.tus.assessment2.repositories;

import ie.jeff.tus.assessment2.model.Booking;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookingRepository extends JpaRepository<@NotNull Booking, @NotNull Long> {

    @Query("SELECT b FROM Booking b WHERE b.table.restaurant.id = :rId")
    List<Booking> findAllByRestaurantId(@Param("rId") Long rId);
}
