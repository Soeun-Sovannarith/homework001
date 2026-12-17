package org.example.homework001.dto;

import org.example.homework001.Model.PaymentStatus;
import org.example.homework001.Model.TicketStatus;

import java.time.LocalDate;

public record TicketRequest(
        String passengerName,
        LocalDate travelDate,
        String sourceStation,
        String destinationStation,
        Double price,
        PaymentStatus paymentStatus,
        TicketStatus ticketStatus,
        String seatNumber) {
}
