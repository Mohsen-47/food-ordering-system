package service.ports.input.service;

import com.food.ordering.system.order.service.domain.event.OrderCreatedEvent;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import service.dto.CreateOrderCommand;
import service.dto.CreateOrderResponse;
import service.mapper.OrderDataMapper;
import service.ports.output.message_publisher.OrderCreatedRequestMessagePublisher;

@Component
@Slf4j
@Validated
@AllArgsConstructor
public class OrderCreateCommandHandler {

    private final OrderDataMapper orderDataMapper;
    private final OrderCreateHelper orderCreateHelper;
    private final OrderCreatedRequestMessagePublisher orderCreatedRequestMessagePublisher;

    @Transactional
    public CreateOrderResponse createOrderCommand(CreateOrderCommand createOrderCommand) {
        OrderCreatedEvent orderEvent = orderCreateHelper.createOrder(createOrderCommand);
        orderCreatedRequestMessagePublisher.publish(orderEvent);
        return orderDataMapper.orderToCreateOrderResponse(orderEvent.getOrder());
    }

}
