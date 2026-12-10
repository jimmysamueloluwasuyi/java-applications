package com.lastma.controllers;

import com.lastma.dtos.request.CreateOffenceRequest;
import com.lastma.dtos.response.ApiResponse;
import com.lastma.services.OffenceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Offence")
public class OffenceController {

    @Autowired
    private OffenceService offenceService;

    @PostMapping("/Create")
    public ResponseEntity<?> createOffence(@RequestBody CreateOffenceRequest request) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, offenceService.createOffence(request)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/Code")
    public ResponseEntity<?> findOffenceByCode(@RequestParam String code) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, offenceService.findOffenceByCode(code)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/All")
    public ResponseEntity<?> getAllOffences() {
        try{
            return new ResponseEntity<>(new ApiResponse(true, offenceService.getAllOffences()), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

}
