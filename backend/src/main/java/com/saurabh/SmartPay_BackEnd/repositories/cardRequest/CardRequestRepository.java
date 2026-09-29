package com.saurabh.SmartPay_BackEnd.repositories.cardRequest;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.saurabh.SmartPay_BackEnd.domain.entities.card.Card;
import com.saurabh.SmartPay_BackEnd.domain.entities.cardRequest.CardRequest;
import com.saurabh.SmartPay_BackEnd.domain.entities.cardRequest.RequestStatus;
import com.saurabh.SmartPay_BackEnd.domain.entities.user.User;

import java.time.LocalDateTime;
import java.util.List;

public interface CardRequestRepository extends JpaRepository<CardRequest, Long> {
    List<CardRequest> findByRequestStatus(RequestStatus requestStatus);

    long countByUserAndRequestCreatedAtAfter(User user, LocalDateTime requestCreatedAt);

    boolean existsByCardAndRequestStatus(Card card, RequestStatus requestStatus);
}
