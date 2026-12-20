package com.example.payment_service.processor.strategy;

import com.example.common_lib.util.RandomizerUtil;
import com.example.payment_service.processor.PaymentProcessor;
import com.example.common_lib.dto.PaymentProcessorRequest;
import com.example.common_lib.dto.PaymentProcessorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import static com.example.payment_service.processor.strategy.CardPaymentProcessor.PAN_CARD_DECLINED;
import static com.example.payment_service.processor.strategy.CardPaymentProcessor.PAN_CARD_EXPIRED;


@Component
@Slf4j
public class NetBankingPaymentProcessor implements PaymentProcessor {

    @Override
    public PaymentProcessorResponse charge(PaymentProcessorRequest request) {

        final String BANK_CODE_FAIL = "BANK_CODE_FAIL";

        String bankCode = request.methodDetails() != null ?
                request.methodDetails().get("bank").toString() : null;

        // simulation
        if (BANK_CODE_FAIL.equals(bankCode)) {
            return new PaymentProcessorResponse.Failure("BANK_REJECTED",
                    "Banked rejected the transaction registration"
            );
        }

        String processorRef = "NBK_PROCESSOR_"+ RandomizerUtil.randomBase64(16);

//        String redirectRef = "http://REDIRECT_BANK.com/"+processorRef;

        return new PaymentProcessorResponse.Pending(processorRef);


    }

}
