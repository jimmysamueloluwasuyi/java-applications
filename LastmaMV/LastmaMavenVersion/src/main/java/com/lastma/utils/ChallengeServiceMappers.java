package com.lastma.utils;

import com.lastma.data.models.Challenge;
import com.lastma.dtos.response.ChallengeResponse;

public class ChallengeServiceMappers {

    public static ChallengeResponse mapResponse(Challenge challenge) {
        ChallengeResponse response = new ChallengeResponse();
        response.setId(challenge.getId());
        response.setTicketId(challenge.getTicketId());
        response.setReason(challenge.getReason());
        response.setStatus(challenge.getStatus());
        response.setDecisionNotes(challenge.getDecisionNotes());
        response.setReviewedByOfficeId(challenge.getReviewedByOfficeId());
        response.setSubmittedAt(challenge.getSubmittedAt());
        response.setReviewedAt(challenge.getReviewedAt());
        return response;
    }
}
