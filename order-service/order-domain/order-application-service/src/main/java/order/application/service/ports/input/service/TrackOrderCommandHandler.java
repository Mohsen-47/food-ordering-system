package order.application.service.ports.input.service;

import com.food.ordering.system.order.service.domain.entity.Order;
import com.food.ordering.system.order.service.domain.exception.OrderNotFoundException;
import com.food.ordering.system.order.service.domain.valueObject.TrackingId;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import order.application.service.dto.TrackOrderQuery;
import order.application.service.dto.TrackOrderResponse;
import order.application.service.mapper.OrderDataMapper;
import order.application.service.ports.output.repository.OrderRepository;

import java.util.Optional;

@Component
@Validated
@Slf4j
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TrackOrderCommandHandler {

    OrderRepository  orderRepository;
    OrderDataMapper orderDataMapper;
    @Transactional(readOnly = true)
    public TrackOrderResponse trackOrder(TrackOrderQuery trackOrderQuery) {
        Optional<Order> order = orderRepository.findByTrackingId(new TrackingId(trackOrderQuery.getOrderTrackingId()));
        if (order.isEmpty()){
            throw new OrderNotFoundException("order with following tracking id does not exist : " + trackOrderQuery.getOrderTrackingId());
        }
        return orderDataMapper.orderToTrackOrderResponse(order.get());
    }
}
