package org.example.homework001.Dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import org.example.homework001.Model.PaymentStatus;

import java.util.List;

public record PaymentStatusUpdateRequest(
        @NotEmpty(message = "ticketIds must not be empty") List<@NotNull(message = "ticketIds must not contain null") Long> ticketIds,
        @NotNull(message = "paymentStatus is required") PaymentStatus paymentStatus) {
}
