package com.saurabh.SmartPay_BackEnd.services.cardRequest;

import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

import com.saurabh.SmartPay_BackEnd.domain.dtos.cardRequest.CardRequestResponseDTO;
import com.saurabh.SmartPay_BackEnd.domain.dtos.cardRequest.CreateCardRequestDTO;
import com.saurabh.SmartPay_BackEnd.domain.entities.user.User;


public interface CardRequestService {
    List<CardRequestResponseDTO> getAllRequests();

    List<CardRequestResponseDTO> getPendingRequests();

    CardRequestResponseDTO getRequestById(Long requestId);

    CardRequestResponseDTO approveRequest(Long requestId);

    CardRequestResponseDTO denyRequest(Long requestId, String denyReason);

    void requestNewCardOtp(User user, HttpServletRequest httpRequest);

    CardRequestResponseDTO createNewCardRequest(
            User user,
            CreateCardRequestDTO dto,
            HttpServletRequest httpRequest
    );
}
