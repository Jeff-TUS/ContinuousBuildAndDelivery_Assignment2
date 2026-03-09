package ie.jeff.tus.assessment2.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
@AllArgsConstructor
public class RestaurantTableDto {

    private Long id;

    private String name;

    private int capacity;

    @Override
    public String toString() {
        return "RestaurantTableDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", capacity=" + capacity +
                '}';
    }
}
