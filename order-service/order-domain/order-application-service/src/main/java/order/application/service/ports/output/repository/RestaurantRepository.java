package order.application.service.ports.output.repository;

import com.food.ordering.system.domain.valueObject.RestaurantId;
import com.food.ordering.system.order.service.domain.entity.Restaurant;

import java.util.Optional;

public interface RestaurantRepository {

    Optional<Restaurant> getRestaurantProductInfo(RestaurantId restaurantId);
}
