package org.example.homework001.Controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.homework001.Exceptions.BadRequestException;
import org.example.homework001.Model.Ticket;
import org.example.homework001.Model.TicketStatus;
import org.example.homework001.Service.TicketService;
import org.example.homework001.Dto.ApiResponse;
import org.example.homework001.Dto.PaymentStatusUpdateRequest;
import org.example.homework001.Dto.TicketRequest;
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

    @GetMapping("/hello")
    public String hello(){
        return "hello";
    }

    @GetMapping("/test")
    public String test(){
        return "test";
    }

    // 201 Created | 400 invalid body
    @PostMapping
    public ResponseEntity<ApiResponse<Ticket>> create(@Valid @RequestBody TicketRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of("Ticket created successfully", HttpStatus.CREATED, service.create(request)));
    }

    // 201 Created | 400 empty list or invalid item
    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<List<Ticket>>> createBulk(
            @RequestBody List<@Valid TicketRequest> requests) {
        if (requests.isEmpty()) {
            throw new BadRequestException("Request list must contain at least one ticket");
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of("Tickets created successfully", HttpStatus.CREATED, service.createAll(requests)));
    }

    // 200 OK (empty list is still 200)
    @GetMapping
    public ResponseEntity<ApiResponse<List<Ticket>>> getAll() {
        return ResponseEntity.ok(ApiResponse.of("Tickets retrieved successfully", HttpStatus.OK, service.findAll()));
    }

    // 200 OK | 400 invalid page/size
    @GetMapping("/paginated")
    public ResponseEntity<ApiResponse<List<Ticket>>> getPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        if (page < 0) {
            throw new BadRequestException("page must be 0 or greater");
        }
        if (size < 1) {
            throw new BadRequestException("size must be 1 or greater");
        }
        return ResponseEntity.ok(ApiResponse.of("Tickets retrieved successfully", HttpStatus.OK,
                service.findPage(page, size)));
    }

    // 200 OK | 400 id not a number | 404 not found
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Ticket>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.of("Ticket retrieved successfully", HttpStatus.OK, service.findById(id)));
    }

    // 200 OK | 400 missing or blank name
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Ticket>>> searchByPassengerName(@RequestParam String passengerName) {
        if (passengerName.isBlank()) {
            throw new BadRequestException("passengerName must not be blank");
        }
        return ResponseEntity.ok(ApiResponse.of("Search completed", HttpStatus.OK,
                service.searchByPassengerName(passengerName)));
    }

    // 200 OK | 400 bad status or date
    @GetMapping("/filter")
    public ResponseEntity<ApiResponse<List<Ticket>>> filter(
            @RequestParam(required = false) TicketStatus ticketStatus,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate travelDate) {
        if (ticketStatus == null && travelDate == null) {
            throw new BadRequestException("Provide at least one of ticketStatus or travelDate");
        }
        return ResponseEntity.ok(ApiResponse.of("Filter completed", HttpStatus.OK,
                service.filter(ticketStatus, travelDate)));
    }

    // 200 OK | 400 invalid body | 404 not found
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Ticket>> update(@PathVariable Long id,
                                                      @Valid @RequestBody TicketRequest request) {
        return ResponseEntity.ok(ApiResponse.of("Ticket updated successfully", HttpStatus.OK,
                service.update(id, request)));
    }

    // 200 OK | 400 invalid body | 404 any id not found
    @PutMapping("/payment-status")
    public ResponseEntity<ApiResponse<List<Ticket>>> updatePaymentStatus(
            @Valid @RequestBody PaymentStatusUpdateRequest request) {
        return ResponseEntity.ok(ApiResponse.of("Payment status updated", HttpStatus.OK,
                service.updatePaymentStatus(request.ticketIds(), request.paymentStatus())));
    }

    // 200 OK | 400 id not a number | 404 not found
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.of("Ticket deleted successfully", HttpStatus.OK, null));
    }
}
