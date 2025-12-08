package com.pasteleria.backend.dto;

import com.pasteleria.backend.models.PaymentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePaymentRequest {
    private PaymentStatus estadoPago;
}

