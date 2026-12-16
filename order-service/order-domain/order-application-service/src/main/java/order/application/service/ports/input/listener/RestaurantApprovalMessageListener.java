package order.application.service.ports.input.listener;

import order.application.service.dto.RestaurantOrderApprovalResponse;

public interface RestaurantApprovalMessageListener {

    void restaurantApproval(RestaurantOrderApprovalResponse request);
    void restaurantRejection(RestaurantOrderApprovalResponse request);
}
