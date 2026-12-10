package com.lastma.services;

import com.lastma.dtos.request.ReviewChallengeRequest;
import com.lastma.dtos.request.SubmitChallengeRequest;
import com.lastma.dtos.response.ChallengeResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ChallengeService {

    ChallengeResponse submitChallenge(SubmitChallengeRequest request);
    ChallengeResponse reviewChallenge(String challengeId, ReviewChallengeRequest request);
    List<ChallengeResponse> findChallengesByTicketId(String ticketId);
    List<ChallengeResponse> getAllChallenges();
}
