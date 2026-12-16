package com.food.ordering.system.order.service.domain.entity;

import com.food.ordering.system.domain.entity.AggregateRoot;
import com.food.ordering.system.domain.valueObject.CustomerId;
import com.food.ordering.system.order.service.domain.valueObject.StreetAddress;

public class Customer extends AggregateRoot<CustomerId> {
    private StreetAddress deliveryAddress;
    private String fullName;

    public StreetAddress getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(StreetAddress deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }


    public Customer(CustomerId customerId) {
        super.setId(customerId);
    }
    public Customer(CustomerId customerId,StreetAddress deliveryAddress, String fullName) {
        super.setId(customerId);
        this.deliveryAddress = deliveryAddress;
        this.fullName = fullName;
    }

}
