package com.lastma.utils;

import com.lastma.data.models.Offence;
import com.lastma.dtos.request.CreateOffenceRequest;
import com.lastma.dtos.response.OffenceResponse;

public class OffenceServiceMappers {

    public static Offence map(CreateOffenceRequest request) {
        Offence offence = new Offence();
        offence.setCode(request.getCode());
        offence.setName(request.getName());
        offence.setDescription(request.getDescription());
        offence.setPenaltyPoints(request.getPenaltyPoints());
        offence.setFirstOffenceFine(request.getFirstOffenceFine());
        offence.setViolationType(request.getViolationType());
        offence.setSubsequentOffenceFine(request.getSubsequentOffenceFine());
        offence.setAdditionalPenaltyDescription(request.getAdditionalPenaltyDescription());
        return offence;
    }

    public static OffenceResponse mapResponse(Offence offence) {
        OffenceResponse response = new OffenceResponse();
        response.setId(offence.getId());
        response.setCode(offence.getCode());
        response.setName(offence.getName());
        response.setDescription(offence.getDescription());
        response.setPenaltyPoints(offence.getPenaltyPoints());
        response.setFirstOffenceFine(offence.getFirstOffenceFine());
        response.setViolationType(offence.getViolationType());
        response.setSubsequentOffenceFine(offence.getSubsequentOffenceFine());
        response.setAdditionalPenaltyDescription(offence.getAdditionalPenaltyDescription());
        return response;
    }
}
