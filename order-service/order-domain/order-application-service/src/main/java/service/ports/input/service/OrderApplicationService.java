package service.ports.input.service;

import jakarta.validation.Valid;
import service.dto.CreateOrderCommand;
import service.dto.CreateOrderResponse;
import service.dto.TrackOrderQuery;
import service.dto.TrackOrderResponse;

public interface OrderApplicationService {

    CreateOrderResponse createOrder(@Valid CreateOrderCommand request);

    TrackOrderResponse trackOrder(@Valid TrackOrderQuery request);
}
