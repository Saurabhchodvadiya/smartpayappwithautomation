package com.saurabh.SmartPay_BackEnd.domain.dtos.cardRequest;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

import com.saurabh.SmartPay_BackEnd.domain.entities.cardRequest.RequestStatus;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CardRequestResponseDTO {
    private Long requestId;
    private String userName;
    private String cardLastFourDigits;
    private LocalDateTime expirationDate;
    private long previousRequestCount;
    private RequestStatus requestStatus;
    private LocalDateTime requestCreatedAt;
    private String requestReason;
    private String denyReason;
}
