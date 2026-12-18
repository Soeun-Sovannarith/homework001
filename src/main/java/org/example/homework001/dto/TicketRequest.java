package org.example.homework001.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.example.homework001.Model.PaymentStatus;
import org.example.homework001.Model.TicketStatus;

import java.time.LocalDate;

public record TicketRequest(
        @NotBlank(message = "passengerName is required") String passengerName,
        @NotNull(message = "travelDate is required") LocalDate travelDate,
        @NotBlank(message = "sourceStation is required") String sourceStation,
        @NotBlank(message = "destinationStation is required") String destinationStation,
        @NotNull(message = "price is required") @Positive(message = "price must be greater than 0") Double price,
        @NotNull(message = "paymentStatus is required") PaymentStatus paymentStatus,
        @NotNull(message = "ticketStatus is required") TicketStatus ticketStatus,
        @NotBlank(message = "seatNumber is required") String seatNumber) {
}
