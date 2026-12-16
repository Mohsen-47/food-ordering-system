package order.application.service.ports.output.repository;

import com.food.ordering.system.order.service.domain.entity.Order;
import com.food.ordering.system.order.service.domain.valueObject.TrackingId;

import java.util.Optional;

public interface OrderRepository {
    Order saveOrder(Order order);
    Optional<Order> findByTrackingId(TrackingId trackingId);
}
