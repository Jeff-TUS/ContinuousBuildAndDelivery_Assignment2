package ie.jeff.tus.assessment2.services;

import ie.jeff.tus.assessment2.dtos.RestaurantTableDto;
import ie.jeff.tus.assessment2.errors.BusinessLogicConstraintViolationException;
import ie.jeff.tus.assessment2.model.Restaurant;
import ie.jeff.tus.assessment2.model.RestaurantTable;
import ie.jeff.tus.assessment2.repositories.TableRepository;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

@Service
public class TableServiceImpl implements TableService {

    private final TableRepository tableRepository;

    public TableServiceImpl(TableRepository tableRepository) {
        this.tableRepository = tableRepository;
    }

    @Override
    public RestaurantTableDto create(Restaurant restaurant, @NotNull RestaurantTableDto restaurantTableDto) {
        System.err.println("Creating restaurant table: " +  restaurantTableDto);
        String name = restaurantTableDto.getName();
        if (tableRepository.existsByNameAndRestaurant(name, restaurant)) {
            throw new BusinessLogicConstraintViolationException("Cannot create table because a table called '" + name + "' because one already exists for the restaurant '" + restaurant.getName() + "'");
        }

        final RestaurantTable table = new RestaurantTable(restaurant, restaurantTableDto);
        tableRepository.save(table);

        return RestaurantTableMapper.toDto(table);
    }
}
