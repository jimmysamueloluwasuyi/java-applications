package com.lastma.controllers;

import com.lastma.dtos.request.IssueTicketRequest;
import com.lastma.dtos.response.ApiResponse;
import com.lastma.services.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Ticket")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @PostMapping("/Issue")
    public ResponseEntity<?> issueTicket(@RequestBody IssueTicketRequest request) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, ticketService.issueTicket(request)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/Number")
    public ResponseEntity<?> findTicketByNumber(@RequestParam String ticketNumber) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, ticketService.findTicketByNumber(ticketNumber)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/Vehicle")
    public ResponseEntity<?> findTicketsByVehicleId(@RequestParam String vehicleId) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, ticketService.findTicketsByVehicleId(vehicleId)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/Officer")
    public ResponseEntity<?> findTicketsByOfficerId(@RequestParam String officerId) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, ticketService.findTicketsByOfficerId(officerId)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/All")
    public ResponseEntity<?> getAllTickets() {
        try{
            return new ResponseEntity<>(new ApiResponse(true, ticketService.getAllTickets()), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

}
