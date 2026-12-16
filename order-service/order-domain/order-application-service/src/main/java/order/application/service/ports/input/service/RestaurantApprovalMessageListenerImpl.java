package order.application.service.ports.input.service;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import order.application.service.dto.RestaurantOrderApprovalResponse;
import order.application.service.ports.input.listener.RestaurantApprovalMessageListener;

@Service
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE , makeFinal = true)
@Slf4j
@Validated
public class RestaurantApprovalMessageListenerImpl implements RestaurantApprovalMessageListener {
    @Override
    public void restaurantApproval(RestaurantOrderApprovalResponse request) {

    }

    @Override
    public void restaurantRejection(RestaurantOrderApprovalResponse request) {

    }
}
