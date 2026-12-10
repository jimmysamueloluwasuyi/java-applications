package com.lastma.dtos.request;

import lombok.Data;

@Data
public class ReviewChallengeRequest {
    private String reviewedByOfficeId;
    private String status;
    private String decisionNotes;
}
