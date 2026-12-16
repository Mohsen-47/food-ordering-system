package order.application.service.ports.output.message_publisher;

import com.food.ordering.system.domain.events.publisher.DomainEventPublisher;
import com.food.ordering.system.order.service.domain.event.OrderCancelledEvent;

public interface OrderCancelledRequestMessagePublisher extends DomainEventPublisher<OrderCancelledEvent> {
}
