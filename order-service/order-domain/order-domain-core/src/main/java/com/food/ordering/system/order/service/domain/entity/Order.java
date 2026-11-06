package com.food.ordering.system.order.service.domain.entity;

import com.food.ordering.system.domain.entity.AggregateRoot;
import com.food.ordering.system.domain.valueObject.*;
import com.food.ordering.system.order.service.domain.exception.OrderDomainException;
import com.food.ordering.system.order.service.domain.valueObject.OrderItemId;
import com.food.ordering.system.order.service.domain.valueObject.StreetAddress;
import com.food.ordering.system.order.service.domain.valueObject.TrackingId;

import java.util.List;
import java.util.UUID;

public class Order extends AggregateRoot<OrderId> {
    private final RestaurantId restaurantId;
    private final CustomerId customerId;
    private final StreetAddress deliveryAddress;
    private final Money price;
    private final List<OrderItem> items;

    private TrackingId trackingId;
    private OrderStatus status;
    private List<String> failureMessages;

    public void pay() {
        if (!this.status.equals(OrderStatus.PENDING)) {
            throw new OrderDomainException("Order Status is not PENDING");
        }
        this.status = OrderStatus.PAID;

    }

    public void approve() {
        if (!this.status.equals(OrderStatus.PAID)) {
            throw new OrderDomainException("Order Status is not paid");
        }
        this.status = OrderStatus.APPROVED;

    }
    private void updateFailureMessages(List<String> failureMessages) {
        if (this.failureMessages != null && failureMessages != null) {
            this.failureMessages.addAll(failureMessages.stream().filter(failureMessage -> !failureMessage.isEmpty()).toList());
        }
        if (this.failureMessages == null) {
            this.failureMessages = failureMessages;
        }
    }

    public void initCancel(List<String> failureMessages) {
        if (!this.status.equals(OrderStatus.PAID)) {
            throw new OrderDomainException("Order Status is not PENDING");
        }
        this.status = OrderStatus.CANCELLING;
        updateFailureMessages(failureMessages);
    }

    public void cancel(List<String> failureMessages) {
        if ((this.status.equals(OrderStatus.CANCELLING) || this.status.equals(OrderStatus.PENDING))) {
            throw new OrderDomainException("Order Status is not CANCELLING or PENDING");
        }
        this.status = OrderStatus.CANCELLED;
        updateFailureMessages(failureMessages);
    }


    public void initialiseOrder() {
        setId(new OrderId(UUID.randomUUID()));
        trackingId = new TrackingId(UUID.randomUUID());
        status = OrderStatus.PENDING;
        initialiseOrderItems();
    }

    public void validateOrder() {
        validateInitialOrder();
        validateTotalPrice();
        validateItemPriceOrder();
    }

    private void validateInitialOrder() {
        if (getId() == null || status == null) {
            throw new OrderDomainException("order is not in correct status to initials");
        }
    }

    private void validateTotalPrice() {
        if (price == null || !price.isGreaterThanZero()) {
            throw new OrderDomainException("total price must be more than zero");
        }
    }

    private void validateItemPriceOrder() {
        Money totalItemPrice = items.stream().map(orderItem -> {
            validateItemPrice(orderItem);
            return orderItem.getSubTotal();
        }).reduce(Money.zero, Money::add);
        if (!totalItemPrice.equals(price)) {
            throw new OrderDomainException("total order price is not equal to order itemPrice List");
        }
    }

    private void validateItemPrice(OrderItem orderItem) {
        if (!orderItem.isPriceValid()) {
            throw new OrderDomainException("item price is not valid");
        }
    }

    private void initialiseOrderItems() {
        long itemId = 1;
        for (OrderItem item : getItems()) {
            item.initialiseOrderItems(super.getId(), new OrderItemId(itemId++));
        }
    }

    private Order(Builder builder) {
        super.setId(builder.orderId);
        restaurantId = builder.restaurantId;
        customerId = builder.customerId;
        deliveryAddress = builder.deliveryAddress;
        price = builder.price;
        items = builder.items;
        trackingId = builder.trackingId;
        status = builder.status;
        failureMessages = builder.failureMessages;
    }


    public RestaurantId getRestaurantId() {
        return restaurantId;
    }

    public CustomerId getCostumerId() {
        return customerId;
    }

    public StreetAddress getDeliveryAddress() {
        return deliveryAddress;
    }

    public Money getPrice() {
        return price;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public TrackingId getTrackingId() {
        return trackingId;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public List<String> getFailureMessages() {
        return failureMessages;
    }

    public static final class Builder {
        private OrderId orderId;
        private RestaurantId restaurantId;
        private CustomerId customerId;
        private StreetAddress deliveryAddress;
        private Money price;
        private List<OrderItem> items;
        private TrackingId trackingId;
        private OrderStatus status;
        private List<String> failureMessages;

        private Builder() {
        }

        public static Builder builder() {
            return new Builder();
        }

        public Builder orderId(OrderId val) {
            orderId = val;
            return this;
        }

        public Builder restaurantId(RestaurantId val) {
            restaurantId = val;
            return this;
        }

        public Builder costumerId(CustomerId val) {
            customerId = val;
            return this;
        }

        public Builder deliveryAddress(StreetAddress val) {
            deliveryAddress = val;
            return this;
        }

        public Builder price(Money val) {
            price = val;
            return this;
        }

        public Builder items(List<OrderItem> val) {
            items = val;
            return this;
        }

        public Builder trackingId(TrackingId val) {
            trackingId = val;
            return this;
        }

        public Builder status(OrderStatus val) {
            status = val;
            return this;
        }

        public Builder failureMessages(List<String> val) {
            failureMessages = val;
            return this;
        }

        public Order build() {
            return new Order(this);
        }
    }
}
