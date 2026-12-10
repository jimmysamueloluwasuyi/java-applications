package com.lastma.utils;

import com.lastma.data.models.Officer;
import com.lastma.dtos.request.RegisterOfficerRequest;
import com.lastma.dtos.response.OfficerResponse;

public class OfficerServiceMappers {

    public static Officer map(RegisterOfficerRequest request) {
        Officer officer = new Officer();
        officer.setFullName(request.getFullName());
        officer.setEmail(request.getEmail());
        officer.setOfficerNumber(request.getOfficerNumber());
        officer.setPhoneNumber(request.getPhoneNumber());
        officer.setPassword(request.getPassword());
        return officer;
    }

    public static OfficerResponse mapResponse(Officer officer) {
        OfficerResponse response = new OfficerResponse();
        response.setId(officer.getId());
        response.setFullName(officer.getFullName());
        response.setEmail(officer.getEmail());
        response.setOfficerNumber(officer.getOfficerNumber());
        response.setPhoneNumber(officer.getPhoneNumber());
        response.setActive(officer.isActive());
        return response;
    }
}
