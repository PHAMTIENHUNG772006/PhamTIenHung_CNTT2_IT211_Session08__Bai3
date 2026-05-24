package com.re.session8.aspect;

import com.re.session8.model.customAnnotion.RequireManagerApproval;
import com.re.session8.model.customAnnotion.RequireOtp;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
@RequiredArgsConstructor
public class SecurityAspect {

    private final HttpServletRequest request;

    @Before("@annotation(requireOtp)")
    public void requireOtp(
            JoinPoint joinPoint,
            RequireOtp requireOtp){

        String otp = request.getParameter("otp");
        if(otp == null || otp.isBlank()){
            throw new RuntimeException("OTP không được để trống");
        }

        if (!"123456".equals(otp)) {
            throw new RuntimeException("Mã OTP không hợp lệ từ chối giao dịch");
        }
    }

    @Before("@annotation(requireManagerApproval)")
    public void requireManagerApproval(
            JoinPoint joinPoint,
            RequireManagerApproval requireManagerApproval
    ){
        String role = request.getHeader("X-Role");

        if (!"MANAGER".equals(role)) {

            throw new RuntimeException(
                    "Chỉ MANAGER mới được hoàn tiền"
            );
        }
    }

}
