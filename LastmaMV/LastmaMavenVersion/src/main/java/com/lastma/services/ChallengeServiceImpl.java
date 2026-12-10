package com.lastma.services;

import com.lastma.data.models.Challenge;
import com.lastma.data.models.Officer;
import com.lastma.data.models.Ticket;
import com.lastma.data.repositories.ChallengeRepository;
import com.lastma.data.repositories.OfficerRepository;
import com.lastma.data.repositories.TicketRepository;
import com.lastma.dtos.request.ReviewChallengeRequest;
import com.lastma.dtos.request.SubmitChallengeRequest;
import com.lastma.dtos.response.ChallengeResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.lastma.utils.ChallengeServiceMappers.mapResponse;

@Service
public class ChallengeServiceImpl implements ChallengeService {

    @Autowired
    private ChallengeRepository challengeRepository;

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private OfficerRepository officerRepository;

    @Override
    public ChallengeResponse submitChallenge(SubmitChallengeRequest request) {
        Optional<Ticket> ticketResult = ticketRepository.findById(request.getTicketId());
        if (ticketResult.isEmpty()) {
            throw new IllegalArgumentException("Ticket not found");
        }
        Ticket ticket = ticketResult.get();

        if ("PAID".equals(ticket.getStatus()) || "DISMISSED".equals(ticket.getStatus())) {
            throw new IllegalArgumentException("This ticket cannot be challenged");
        }

        Challenge challenge = new Challenge();
        challenge.setTicketId(ticket.getId());
        challenge.setReason(request.getReason());
        challenge.setStatus("PENDING");
        challenge.setSubmittedAt(LocalDate.now());

        ticket.setStatus("CHALLENGED");
        ticketRepository.save(ticket);

        Challenge savedChallenge = challengeRepository.save(challenge);
        return mapResponse(savedChallenge);
    }

    @Override
    public ChallengeResponse reviewChallenge(String challengeId, ReviewChallengeRequest request) {
        Optional<Challenge> challengeResult = challengeRepository.findById(challengeId);
        if (challengeResult.isEmpty()) {
            throw new IllegalArgumentException("Challenge not found");
        }
        Challenge challenge = challengeResult.get();

        if (!"PENDING".equals(challenge.getStatus())) {
            throw new IllegalArgumentException("Challenge already reviewed");
        }

        Optional<Officer> officerResult = officerRepository.findById(request.getReviewedByOfficeId());
        if (officerResult.isEmpty()) {
            throw new IllegalArgumentException("Officer not found");
        }

        Optional<Ticket> ticketResult = ticketRepository.findById(challenge.getTicketId());
        if (ticketResult.isEmpty()) {
            throw new IllegalArgumentException("Ticket not found");
        }
        Ticket ticket = ticketResult.get();

        challenge.setReviewedByOfficeId(request.getReviewedByOfficeId());
        challenge.setDecisionNotes(request.getDecisionNotes());
        challenge.setStatus(request.getStatus());
        challenge.setReviewedAt(LocalDate.now());

        if ("APPROVED".equalsIgnoreCase(request.getStatus())) {
            ticket.setStatus("DISMISSED");
        } else {
            ticket.setStatus("UNPAID");
        }
        ticketRepository.save(ticket);

        Challenge savedChallenge = challengeRepository.save(challenge);
        return mapResponse(savedChallenge);
    }

    @Override
    public List<ChallengeResponse> findChallengesByTicketId(String ticketId) {
        List<Challenge> challenges = challengeRepository.findByTicketId(ticketId);
        List<ChallengeResponse> responses = new ArrayList<>();
        for (Challenge challenge : challenges) {
            responses.add(mapResponse(challenge));
        }
        return responses;
    }

    @Override
    public List<ChallengeResponse> getAllChallenges() {
        List<Challenge> challenges = challengeRepository.findAll();
        List<ChallengeResponse> responses = new ArrayList<>();
        for (Challenge challenge : challenges) {
            responses.add(mapResponse(challenge));
        }
        return responses;
    }
}
