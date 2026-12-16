package order.application.service.ports.input.service;

import com.food.ordering.system.order.service.domain.event.OrderCreatedEvent;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;
import order.application.service.dto.CreateOrderCommand;
import order.application.service.dto.CreateOrderResponse;
import order.application.service.mapper.OrderDataMapper;
import order.application.service.ports.output.message_publisher.OrderCreatedRequestMessagePublisher;

@Component
@Slf4j
@Validated
@AllArgsConstructor
public class OrderCreateCommandHandler {

    private final OrderDataMapper orderDataMapper;
    private final OrderCreateHelper orderCreateHelper;
    private final OrderCreatedRequestMessagePublisher orderCreatedRequestMessagePublisher;

    public CreateOrderResponse createOrderCommand(CreateOrderCommand createOrderCommand) {
        OrderCreatedEvent orderEvent = orderCreateHelper.createOrder(createOrderCommand);
        orderCreatedRequestMessagePublisher.publish(orderEvent);
        return orderDataMapper.orderToCreateOrderResponse(orderEvent.getOrder(),"order created successfully");
    }

}
