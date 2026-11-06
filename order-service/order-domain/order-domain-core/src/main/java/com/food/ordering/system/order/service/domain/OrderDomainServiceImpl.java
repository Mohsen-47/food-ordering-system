package com.food.ordering.system.order.service.domain;

import com.food.ordering.system.order.service.domain.entity.Order;
import com.food.ordering.system.order.service.domain.entity.Product;
import com.food.ordering.system.order.service.domain.entity.Restaurant;
import com.food.ordering.system.order.service.domain.event.OrderCancelledEvent;
import com.food.ordering.system.order.service.domain.event.OrderCreatedEvent;
import com.food.ordering.system.order.service.domain.event.OrderPaidEvent;
import lombok.extern.slf4j.Slf4j;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
@Slf4j
public class OrderDomainServiceImpl implements  OrderDomainService {

    private final String UTC = "UTC";

    @Override
    public OrderCreatedEvent validateAndInitiateOrder(Order order, Restaurant restaurant) {
        validateRestaurant(restaurant);
        setOrderProductInformation(order , restaurant);
        order.validateOrder();
        order.initialiseOrder();
        log.info("order is initiated with id : {}",order.getId().getValue());
        return new OrderCreatedEvent(order, ZonedDateTime.now(ZoneId.of(UTC)));
    }

    private void setOrderProductInformation(Order order, Restaurant restaurant) {
        order.getItems().forEach(itemInOrder -> {
            restaurant.getProducts().forEach(restaurantProduct -> {
                Product currentProduct = itemInOrder.getProduct();
                if (currentProduct.equals(restaurantProduct)) {
                    currentProduct.updateConfirmedNameAndPrice(restaurantProduct.getName(),restaurantProduct.getPrice());
                }

            });
        });
    }

    private void validateRestaurant(Restaurant restaurant) {
    }

    @Override
    public OrderCancelledEvent cancelOrderPayment(Order order, List<String> failureMessages) {
        order.initCancel(failureMessages);
        log.info("order is cancelled with id : {}",order.getId().getValue());
        return new OrderCancelledEvent(order, ZonedDateTime.now(ZoneId.of(UTC)));
    }

    @Override
    public void approveOrder(Order order) {
        order.approve();
        log.info("Order approved with id : {}",order.getId().getValue());
    }

    @Override
    public OrderPaidEvent payOrder(Order order) {
        order.pay();
        log.info("order is paid with id : {}",order.getId().getValue());
        return new OrderPaidEvent(order, ZonedDateTime.now(ZoneId.of(UTC)));
    }

    @Override
    public void cancelOrder(Order order, List<String> failureMessages) {
        order.cancel(failureMessages);
        log.info("Order cancelled with id : {}",order.getId().getValue());
    }
}
