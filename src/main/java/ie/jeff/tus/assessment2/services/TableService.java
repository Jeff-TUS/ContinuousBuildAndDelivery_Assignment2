package ie.jeff.tus.assessment2.services;

import ie.jeff.tus.assessment2.dtos.RestaurantTableDto;
import ie.jeff.tus.assessment2.model.Restaurant;
import org.springframework.stereotype.Service;

@Service
public interface TableService {

    RestaurantTableDto create(Restaurant restaurantId, RestaurantTableDto restaurantTableDto);
}
