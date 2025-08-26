package com.vestiga.dto;

import lombok.Data;

@Data
public class PaymentRequest {
    private String applicationId;
    private Double amount;
    private String productInfo;
    private String firstName;
    private String email;
}
