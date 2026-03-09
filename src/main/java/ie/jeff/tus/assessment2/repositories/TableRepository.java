package ie.jeff.tus.assessment2.repositories;

import ie.jeff.tus.assessment2.model.Restaurant;
import ie.jeff.tus.assessment2.model.RestaurantTable;
import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TableRepository extends JpaRepository<@NotNull RestaurantTable, @NotNull Long> {

    boolean existsByNameAndRestaurant(String name, Restaurant restaurant);
}
