package ie.jeff.tus.assessment2.model;

import ie.jeff.tus.assessment2.errors.BusinessLogicConstraintViolationException;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalTime;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class Restaurant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    @NotEmpty
    @Setter
    private String name;

    @Setter
    private LocalTime openingTime;

    @Setter
    private LocalTime closingTime;

    @OneToMany(mappedBy = "restaurant", cascade = CascadeType.ALL, orphanRemoval = true)
    @Getter
    private List<RestaurantTable> tables;

    @PreRemove
    public void preRemovalCheck() {
        System.err.println("Running pre-removal check");
        if (!tables.isEmpty()) {
            throw new BusinessLogicConstraintViolationException("Cannot delete a restaurant which has tables.");
        }
    }

    @Override
    public String toString() {
        return "Restaurant{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", openingTime=" + openingTime +
                ", closingTime=" + closingTime +
                ", tables=" + tables +
                '}';
    }
}
