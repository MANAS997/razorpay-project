package com.example.payment_service.processor.strategy;

import com.example.common_lib.util.RandomizerUtil;
import com.example.payment_service.processor.PaymentProcessor;
import com.example.common_lib.dto.PaymentProcessorRequest;
import com.example.common_lib.dto.PaymentProcessorResponse;
import org.springframework.stereotype.Component;


@Component
public class UpiPaymentProcessor implements PaymentProcessor {

    @Override
    public PaymentProcessorResponse charge(PaymentProcessorRequest request) {
        final String VPA_CODE_FAIL = "fail@okaxis";
        //virtual payment address or upi_id

        String bankCode = request.methodDetails() != null ?
                request.methodDetails().get("vpa").toString() : null;

        // simulation
        if (VPA_CODE_FAIL.equals(bankCode)) {
            return new PaymentProcessorResponse.Failure("UPI_REJECTED",
                    "Banked rejected the transaction registration"
            );
        }

        String processorRef = "UPI_PROCESSOR_"+ RandomizerUtil.randomBase64(16);

        return new PaymentProcessorResponse.Pending(processorRef);
    }
}
