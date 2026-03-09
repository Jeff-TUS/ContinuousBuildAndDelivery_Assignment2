package ie.jeff.tus.assessment2.services;

import ie.jeff.tus.assessment2.dtos.BookingResponseDto;
import ie.jeff.tus.assessment2.dtos.RestaurantResponseDto;
import ie.jeff.tus.assessment2.dtos.RestaurantRequestDto;
import ie.jeff.tus.assessment2.dtos.RestaurantTableDto;
import ie.jeff.tus.assessment2.errors.BusinessLogicConstraintViolationException;
import ie.jeff.tus.assessment2.errors.RestaurantNotFoundException;
import ie.jeff.tus.assessment2.model.Booking;
import ie.jeff.tus.assessment2.model.Restaurant;
import ie.jeff.tus.assessment2.repositories.BookingRepository;
import ie.jeff.tus.assessment2.repositories.RestaurantRepository;
import jakarta.transaction.Transactional;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final TableService tableService;
    private final BookingRepository bookingRepository;


    @Autowired // not necessary but included in order to be explicit about autowiring
    public RestaurantServiceImpl(RestaurantRepository restaurantRepository, TableService tableService, BookingRepository bookingRepository) {
        this.restaurantRepository = restaurantRepository;
        this.tableService = tableService;
        this.bookingRepository = bookingRepository;
    }

    @Override
    public List<RestaurantResponseDto> getAllRestaurants() {
        return restaurantRepository.findAll()
                .stream().map(RestaurantMapper::toDto)
                .toList();
    }

    @Override
    public RestaurantResponseDto getRestaurantById(final @NotNull Long id) {
        return restaurantRepository.findById(id)
                .map(RestaurantMapper::toDto)
                .orElseThrow(() -> new RestaurantNotFoundException(id));
    }

    @Override
    public List<RestaurantTableDto> getTables(final @NotNull Long restaurantId) {
        final Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RestaurantNotFoundException(restaurantId));

        final List<RestaurantTableDto> dtos = restaurant.getTables().stream().map(RestaurantTableMapper::toDto).toList();
        return dtos;
    }

    @Override
    public List<BookingResponseDto> getBookings(@NotNull Long restaurantId) {

        //confirm that restaurant exists
        restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new RestaurantNotFoundException(restaurantId));

        final List<BookingResponseDto> dtos =
                bookingRepository.findAllByRestaurantId(restaurantId)
                .stream().map(BookingMapper::toDto).toList();

        return dtos;
    }

    @Override
    public RestaurantResponseDto create(final @NotNull RestaurantRequestDto restaurantRequestDto) {
        final Restaurant restaurant = new Restaurant();
        restaurant.setName(restaurantRequestDto.getName());
        restaurant.setOpeningTime(restaurantRequestDto.getOpeningTime());
        restaurant.setClosingTime(restaurantRequestDto.getClosingTime());

        try {
            final Restaurant saved = restaurantRepository.save(restaurant);
            return RestaurantMapper.toDto(saved);
        } catch (final DataIntegrityViolationException e) {
            throw new BusinessLogicConstraintViolationException("Business or Domain rule violation while creating a Restaurant: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public RestaurantTableDto createTable(final @NotNull Long restaurantId, final @NotNull RestaurantTableDto restaurantTableDto) {

        //confirm that the restaurant exists
        final Restaurant restaurant = restaurantRepository.findByIdForUpdate(restaurantId)
                .orElseThrow(() -> new RestaurantNotFoundException(restaurantId));

        try {
            final RestaurantTableDto result = tableService.create(restaurant, restaurantTableDto);
            return result;
        } catch (final DataIntegrityViolationException e) {
            throw new BusinessLogicConstraintViolationException("Business or Domain rule violation while creating a Table: " + e.getMessage());
        }
    }

    @Override
    public void deleteRestaurantById(final @NotNull Long id) {
        final Restaurant restaurant = restaurantRepository.findById(id)
                .orElse(null);

        if (restaurant == null) {
            throw new RestaurantNotFoundException(id);
        }
        restaurantRepository.delete(restaurant);
    }
}
