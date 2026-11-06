package service.ports.input.listener;

import service.dto.PaymentResponse;

public interface PaymentResponseMessageListener {

    void paymentCompleted(PaymentResponse request);
    void paymentCancelled(PaymentResponse request);
}
