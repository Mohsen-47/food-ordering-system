package order.application.service.ports.input.service;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import order.application.service.dto.PaymentResponse;
import order.application.service.ports.input.listener.PaymentResponseMessageListener;

@Service
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE , makeFinal = true)
@Slf4j
@Validated
public class PaymentResponseMessageListenerImpl implements PaymentResponseMessageListener {
    @Override
    public void paymentCompleted(PaymentResponse request) {

    }

    @Override
    public void paymentCancelled(PaymentResponse request) {

    }
}
