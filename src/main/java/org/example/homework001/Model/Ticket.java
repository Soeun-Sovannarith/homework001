package org.example.homework001.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.homework001.Model.PaymentStatus;
import org.example.homework001.Model.TicketStatus;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ticket {
    private Long ticketId;
    private String passengerName;
    private LocalDate travelDate;
    private String sourceStation;
    private String destinationStation;
    private Double price;
    private PaymentStatus paymentStatus;
    private TicketStatus ticketStatus;
    private String seatNumber;
}
