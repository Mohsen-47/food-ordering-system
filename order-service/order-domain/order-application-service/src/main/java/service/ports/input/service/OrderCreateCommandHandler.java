package service.ports.input.service;

import com.food.ordering.system.domain.exception.DomainException;
import com.food.ordering.system.order.service.domain.OrderDomainService;
import com.food.ordering.system.order.service.domain.entity.Customer;
import com.food.ordering.system.order.service.domain.exception.OrderDomainException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import service.dto.CreateOrderCommand;
import service.dto.CreateOrderResponse;
import service.mapper.OrderDataMapper;
import service.ports.output.repository.CustomerRepository;
import service.ports.output.repository.OrderRepository;
import service.ports.output.repository.RestaurantRepository;

import java.util.Optional;
import java.util.UUID;

@Component
@Slf4j
@Validated
@AllArgsConstructor
public class OrderCreateCommandHandler {

    private final OrderDomainService orderDomainService;
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final RestaurantRepository restaurantRepository;
    private final OrderDataMapper  orderDataMapper;

    @Transactional
    public CreateOrderResponse createOrderCommand(CreateOrderCommand createOrderCommand) {
        checkForExistingCustomer(createOrderCommand.getCustomerId());
    }

    private void checkForExistingCustomer(UUID customerId) {
        Optional<Customer> customer = customerRepository.findCustomer(customerId);
        if (!customer.isPresent()) {
            log.info("Customer not found with id {}", customerId);
            throw new OrderDomainException("Customer not found with id " + customerId);
        }
    }
}
