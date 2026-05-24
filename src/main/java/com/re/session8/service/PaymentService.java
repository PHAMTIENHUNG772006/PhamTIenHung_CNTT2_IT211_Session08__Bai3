package com.re.session8.service;

import com.re.session8.model.dto.request.DomesticPaymentRequest;
import com.re.session8.model.dto.request.InternationalPaymentRequest;
import com.re.session8.model.dto.request.RefundRequestDto;

public interface PaymentService {
    public String processDomesticPayment(DomesticPaymentRequest request);
    public String processInternationalPayment(InternationalPaymentRequest request);
    public String processRefund(RefundRequestDto request);
}
