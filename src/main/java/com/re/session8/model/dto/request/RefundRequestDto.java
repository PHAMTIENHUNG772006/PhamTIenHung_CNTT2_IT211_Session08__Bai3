package com.re.session8.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RefundRequestDto {
    @NotBlank(message = "Mã giao dịch không được để trống")
    @Pattern(
            regexp = "^[A-Z0-9]+$",
            message = "Mã giao dịch không hợp lệ"
    )
    private String transactionCode;
    @NotNull(message = "số tiền không được để trống")
    private Double amount;
}
