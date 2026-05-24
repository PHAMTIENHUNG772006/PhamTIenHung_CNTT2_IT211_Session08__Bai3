package com.re.session8.controller;

import com.re.session8.model.dto.request.DomesticPaymentRequest;
import com.re.session8.model.dto.request.InternationalPaymentRequest;
import com.re.session8.model.dto.request.RefundRequestDto;
import com.re.session8.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public String domesticPayment(
            @Valid
            @RequestBody
            DomesticPaymentRequest request
    ) {

        return paymentService
                .processDomesticPayment(request);
    }


    @PostMapping("/international")
    public String internationalPayment(
            @Valid
            @RequestBody
            InternationalPaymentRequest request
    ) {

        return paymentService
                .processInternationalPayment(request);
    }

    @PostMapping("/refund")
    public String refund(
            @Valid
            @RequestBody
            RefundRequestDto request
    ) {

        return paymentService
                .processRefund(request);
    }
}
