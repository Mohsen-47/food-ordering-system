package service.ports.input.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;
import service.dto.TrackOrderQuery;
import service.dto.TrackOrderResponse;

@Component
@Validated
@Slf4j
public class TrackOrderCommandHandler {

    public TrackOrderResponse trackOrder(TrackOrderQuery trackOrderQuery) {

    }
}
