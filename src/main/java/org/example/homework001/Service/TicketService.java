package org.example.homework001.Service;

import org.example.homework001.dto.TicketRequest;
import org.example.homework001.Model.PaymentStatus;
import org.example.homework001.Model.Ticket;
import org.example.homework001.Model.TicketStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    private final List<Ticket> tickets = new ArrayList<>();
    private long nextId = 1;

    public synchronized Ticket create(TicketRequest r) {
        Ticket t = new Ticket();
        t.setTicketId(nextId++);
        apply(t, r);
        tickets.add(t);
        return t;
    }

    public synchronized List<Ticket> createAll(List<TicketRequest> requests) {
        return requests.stream().map(this::create).toList();
    }

    public synchronized List<Ticket> findAll() {
        return new ArrayList<>(tickets);
    }

    public synchronized List<Ticket> findPage(int page, int size) {
        int s = Math.max(size, 1);
        int from = Math.min(Math.max(page, 0) * s, tickets.size());
        int to = Math.min(from + s, tickets.size());
        return new ArrayList<>(tickets.subList(from, to));
    }

    public synchronized Optional<Ticket> findById(Long id) {
        return tickets.stream().filter(t -> t.getTicketId().equals(id)).findFirst();
    }

    public synchronized List<Ticket> searchByPassengerName(String name) {
        return tickets.stream()
                .filter(t -> t.getPassengerName() != null
                        && t.getPassengerName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    public synchronized List<Ticket> filter(TicketStatus status, LocalDate travelDate) {
        return tickets.stream()
                .filter(t -> status == null || t.getTicketStatus() == status)
                .filter(t -> travelDate == null || travelDate.equals(t.getTravelDate()))
                .toList();
    }

    public synchronized Optional<Ticket> update(Long id, TicketRequest r) {
        return findById(id).map(t -> {
            apply(t, r);
            return t;
        });
    }

    public synchronized List<Ticket> updatePaymentStatus(List<Long> ids, PaymentStatus status) {
        List<Ticket> updated = new ArrayList<>();
        for (Ticket t : tickets) {
            if (ids.contains(t.getTicketId())) {
                t.setPaymentStatus(status);
                updated.add(t);
            }
        }
        return updated;
    }

    public synchronized boolean delete(Long id) {
        return tickets.removeIf(t -> t.getTicketId().equals(id));
    }

    private void apply(Ticket t, TicketRequest r) {
        t.setPassengerName(r.passengerName());
        t.setTravelDate(r.travelDate());
        t.setSourceStation(r.sourceStation());
        t.setDestinationStation(r.destinationStation());
        t.setPrice(r.price());
        t.setPaymentStatus(r.paymentStatus());
        t.setTicketStatus(r.ticketStatus());
        t.setSeatNumber(r.seatNumber());
    }
}
