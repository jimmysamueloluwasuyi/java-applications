package com.lastma.controllers;

import com.lastma.dtos.request.MakePaymentRequest;
import com.lastma.dtos.response.ApiResponse;
import com.lastma.services.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/Pay")
    public ResponseEntity<?> makePayment(@RequestBody MakePaymentRequest request) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, paymentService.makePayment(request)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/Reference")
    public ResponseEntity<?> findPaymentByReference(@RequestParam String paymentReference) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, paymentService.findPaymentByReference(paymentReference)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/Ticket")
    public ResponseEntity<?> findPaymentsByTicketId(@RequestParam String ticketId) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, paymentService.findPaymentsByTicketId(ticketId)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/All")
    public ResponseEntity<?> getAllPayments() {
        try{
            return new ResponseEntity<>(new ApiResponse(true, paymentService.getAllPayments()), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

}
