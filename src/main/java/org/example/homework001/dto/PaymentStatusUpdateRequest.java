package org.example.homework001.dto;

import org.example.homework001.Model.PaymentStatus;

import java.util.List;

public record PaymentStatusUpdateRequest(List<Long> ticketIds, PaymentStatus paymentStatus) {
}
