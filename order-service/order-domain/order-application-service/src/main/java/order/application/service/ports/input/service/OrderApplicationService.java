package order.application.service.ports.input.service;

import jakarta.validation.Valid;
import order.application.service.dto.CreateOrderCommand;
import order.application.service.dto.CreateOrderResponse;
import order.application.service.dto.TrackOrderQuery;
import order.application.service.dto.TrackOrderResponse;

public interface OrderApplicationService {

    CreateOrderResponse createOrder(@Valid CreateOrderCommand request);

    TrackOrderResponse trackOrder(@Valid TrackOrderQuery request);
}
