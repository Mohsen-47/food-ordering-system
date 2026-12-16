package order.application.service.ports.input.listener;

import order.application.service.dto.PaymentResponse;

public interface PaymentResponseMessageListener {

    void paymentCompleted(PaymentResponse request);
    void paymentCancelled(PaymentResponse request);
}
