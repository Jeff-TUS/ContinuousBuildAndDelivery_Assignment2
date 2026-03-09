package ie.jeff.tus.assessment2.model;

import ie.jeff.tus.assessment2.dtos.RestaurantTableDto;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNull;

//This entity is named 'RestaurantTable' to avoid conflict with 'Table'
// which may cause problems with the database
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class RestaurantTable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty
    private String name;

    private int capacity;

    @ManyToOne(optional = false)
    @JoinColumn(name = "restaurant_id")
    @Getter
    private Restaurant restaurant;

    public RestaurantTable(final @NotNull Restaurant restaurant, final @NotNull RestaurantTableDto restaurantTableDto) {
        System.err.println("Creating  restaurant table from a dto: " +  restaurantTableDto);
        id = restaurantTableDto.getId();
        name = restaurantTableDto.getName();
        capacity = restaurantTableDto.getCapacity();
        setRestaurant(restaurant);
    }

    void setRestaurant(final @NotNull Restaurant restaurant) {
        if (this.restaurant != null) {
            throw new IllegalStateException("restaurant already set");
        }

        this.restaurant = restaurant;
    }
}
