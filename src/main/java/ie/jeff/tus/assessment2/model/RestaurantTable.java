package ie.jeff.tus.assessment2.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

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

    private int capacity;

    @ManyToOne(optional = false)
    @JoinColumn(name = "restaurant_id")
    @Getter
    private Restaurant restaurant;

    void setRestaurant(Restaurant restaurant) {
        if (this.restaurant != null) {
            throw new IllegalStateException("restaurant already set");
        }

        this.restaurant = restaurant;
    }
}
