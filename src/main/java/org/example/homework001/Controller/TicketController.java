package org.example.homework001.Controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.homework001.dto.ApiResponse;
import org.example.homework001.dto.PaymentStatusUpdateRequest;
import org.example.homework001.dto.TicketRequest;
import org.example.homework001.Model.Ticket;
import org.example.homework001.Model.TicketStatus;
import org.example.homework001.Service.TicketService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
@RequiredArgsConstructor
@Tag(name = "Tickets")
public class TicketController {

    private final TicketService service;

    @PostMapping
    public ResponseEntity<ApiResponse<Ticket>> create(@RequestBody TicketRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of("Ticket created successfully", HttpStatus.CREATED, service.create(request)));
    }

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<List<Ticket>>> createBulk(@RequestBody List<TicketRequest> requests) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of("Tickets created successfully", HttpStatus.CREATED, service.createAll(requests)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Ticket>>> getAll() {
        return ResponseEntity.ok(ApiResponse.of("Tickets retrieved successfully", HttpStatus.OK, service.findAll()));
    }

    @GetMapping("/paginated")
    public ResponseEntity<ApiResponse<List<Ticket>>> getPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.of("Tickets retrieved successfully", HttpStatus.OK,
                service.findPage(page, size)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Ticket>> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(t -> ResponseEntity.ok(ApiResponse.of("Ticket retrieved successfully", HttpStatus.OK, t)))
                .orElseGet(() -> notFound(id));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Ticket>>> searchByPassengerName(@RequestParam String passengerName) {
        return ResponseEntity.ok(ApiResponse.of("Search completed", HttpStatus.OK,
                service.searchByPassengerName(passengerName)));
    }

    @GetMapping("/filter")
    public ResponseEntity<ApiResponse<List<Ticket>>> filter(
            @RequestParam(required = false) TicketStatus ticketStatus,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate travelDate) {
        return ResponseEntity.ok(ApiResponse.of("Filter completed", HttpStatus.OK,
                service.filter(ticketStatus, travelDate)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Ticket>> update(@PathVariable Long id, @RequestBody TicketRequest request) {
        return service.update(id, request)
                .map(t -> ResponseEntity.ok(ApiResponse.of("Ticket updated successfully", HttpStatus.OK, t)))
                .orElseGet(() -> notFound(id));
    }

    @PutMapping("/payment-status")
    public ResponseEntity<ApiResponse<List<Ticket>>> updatePaymentStatus(
            @RequestBody PaymentStatusUpdateRequest request) {
        return ResponseEntity.ok(ApiResponse.of("Payment status updated", HttpStatus.OK,
                service.updatePaymentStatus(request.ticketIds(), request.paymentStatus())));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        if (service.delete(id)) {
            return ResponseEntity.ok(ApiResponse.of("Ticket deleted successfully", HttpStatus.OK, null));
        }
        return notFound(id);
    }

    private <T> ResponseEntity<ApiResponse<T>> notFound(Long id) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.of("Ticket with id " + id + " not found", HttpStatus.NOT_FOUND, null));
    }
}
