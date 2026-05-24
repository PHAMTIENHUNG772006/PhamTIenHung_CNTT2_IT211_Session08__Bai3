package com.re.session8.service;

import com.re.session8.model.customAnnotion.RequireManagerApproval;
import com.re.session8.model.customAnnotion.RequireOtp;
import com.re.session8.model.dto.request.DomesticPaymentRequest;
import com.re.session8.model.dto.request.InternationalPaymentRequest;
import com.re.session8.model.dto.request.RefundRequestDto;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    public String processDomesticPayment(
            DomesticPaymentRequest request
    ) {

        return "Thanh toán nội địa thành công";
    }

    @RequireOtp
    public String processInternationalPayment(
            InternationalPaymentRequest request
    ) {

        return "Thanh toán quốc tế thành công";
    }

    @RequireManagerApproval
    public String processRefund(
            RefundRequestDto request
    ) {

        return "Hoàn tiền thành công";
    }
}
