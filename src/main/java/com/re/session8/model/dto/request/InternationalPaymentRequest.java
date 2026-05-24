package com.re.session8.model.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class InternationalPaymentRequest {

    @NotNull(message = "số tiền không được để trống")
    private Double amount;

    @NotBlank(message = "Loại ngoại tệ khog được để trống")
    private String currency;
}