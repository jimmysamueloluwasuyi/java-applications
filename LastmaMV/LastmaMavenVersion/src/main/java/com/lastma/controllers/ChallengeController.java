package com.lastma.controllers;

import com.lastma.dtos.request.ReviewChallengeRequest;
import com.lastma.dtos.request.SubmitChallengeRequest;
import com.lastma.dtos.response.ApiResponse;
import com.lastma.services.ChallengeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Challenge")
public class ChallengeController {

    @Autowired
    private ChallengeService challengeService;

    @PostMapping("/Submit")
    public ResponseEntity<?> submitChallenge(@RequestBody SubmitChallengeRequest request) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, challengeService.submitChallenge(request)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @PatchMapping("/Review")
    public ResponseEntity<?> reviewChallenge(@RequestParam String challengeId, @RequestBody ReviewChallengeRequest request) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, challengeService.reviewChallenge(challengeId, request)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/Ticket")
    public ResponseEntity<?> findChallengesByTicketId(@RequestParam String ticketId) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, challengeService.findChallengesByTicketId(ticketId)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/All")
    public ResponseEntity<?> getAllChallenges() {
        try{
            return new ResponseEntity<>(new ApiResponse(true, challengeService.getAllChallenges()), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

}
