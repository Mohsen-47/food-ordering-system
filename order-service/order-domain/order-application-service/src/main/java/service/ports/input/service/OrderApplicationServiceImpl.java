package service.ports.input.service;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import service.dto.CreateOrderCommand;
import service.dto.CreateOrderResponse;
import service.dto.TrackOrderQuery;
import service.dto.TrackOrderResponse;

@Service
@Validated
@Slf4j
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE , makeFinal = true)
public class OrderApplicationServiceImpl implements OrderApplicationService{

    OrderCreateCommandHandler orderCreateCommandHandler;
    TrackOrderCommandHandler trackOrderCommandHandler;

    @Override
    public CreateOrderResponse createOrder(CreateOrderCommand request) {
        return orderCreateCommandHandler.createOrderCommand(request);
    }

    @Override
    public TrackOrderResponse trackOrder(TrackOrderQuery request) {
        return trackOrderCommandHandler.trackOrder(request);
    }
}
