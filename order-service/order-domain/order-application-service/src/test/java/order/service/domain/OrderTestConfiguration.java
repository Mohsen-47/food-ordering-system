package order.service.domain;
import com.food.ordering.system.order.service.domain.OrderDomainService;
import com.food.ordering.system.order.service.domain.OrderDomainServiceImpl;
import org.mockito.Mockito;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import order.application.service.ports.output.message_publisher.OrderCancelledRequestMessagePublisher;
import order.application.service.ports.output.message_publisher.OrderCreatedRequestMessagePublisher;
import order.application.service.ports.output.message_publisher.OrderPaidRestaurantMessagePublisher;
import order.application.service.ports.output.repository.CustomerRepository;
import order.application.service.ports.output.repository.OrderRepository;
import order.application.service.ports.output.repository.RestaurantRepository;

@SpringBootApplication(scanBasePackages = "order.application.service")
public class OrderTestConfiguration {

    @Bean
    public OrderCreatedRequestMessagePublisher orderCreatedRequestMessagePublisher(){
        return Mockito.mock(OrderCreatedRequestMessagePublisher.class);
    }

    @Bean
    public OrderCancelledRequestMessagePublisher orderCancelledRequestMessagePublisher(){
        return Mockito.mock(OrderCancelledRequestMessagePublisher.class);
    }

    @Bean
    public OrderPaidRestaurantMessagePublisher orderPaidRestaurantMessagePublisher(){
        return Mockito.mock(OrderPaidRestaurantMessagePublisher.class);
    }
    @Bean
    public OrderRepository  orderRepository(){
        return Mockito.mock(OrderRepository.class);
    }

    @Bean
    public CustomerRepository customerRepository(){
        return Mockito.mock(CustomerRepository.class);
    }

    @Bean
    public RestaurantRepository restaurantRepository(){
        return Mockito.mock(RestaurantRepository.class);
    }
    @Bean
    public OrderDomainService orderDomainService(){
        return new OrderDomainServiceImpl();
    }
}
