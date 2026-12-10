package com.lastma.dtos.request;

import lombok.Data;

@Data
public class SubmitChallengeRequest {
    private String ticketId;
    private String reason;
}
