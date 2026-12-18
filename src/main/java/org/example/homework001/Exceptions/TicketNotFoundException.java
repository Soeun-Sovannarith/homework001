package org.example.homework001.Exceptions;

import java.util.List;

public class TicketNotFoundException extends RuntimeException {

    public TicketNotFoundException(Long id) {
        super("Ticket with id " + id + " not found");
    }

    public TicketNotFoundException(List<Long> ids) {
        super("Tickets not found for ids " + ids);
    }
}
