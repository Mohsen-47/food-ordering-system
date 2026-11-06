package service.ports.input.listener;

import service.dto.RestaurantOrderApprovalResponse;

public interface RestaurantApprovalMessageListener {

    void restaurantApproval(RestaurantOrderApprovalResponse request);
    void restaurantRejection(RestaurantOrderApprovalResponse request);
}
