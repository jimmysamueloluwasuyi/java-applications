package com.lastma.services;

import com.lastma.dtos.request.LoginOfficerRequest;
import com.lastma.dtos.request.RegisterOfficerRequest;
import com.lastma.dtos.response.OfficerResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface OfficerService {

    OfficerResponse registerOfficer(RegisterOfficerRequest request);
    OfficerResponse loginOfficer(LoginOfficerRequest request);
    OfficerResponse findOfficerByNumber(String officerNumber);
    List<OfficerResponse> getAllOfficers();
    OfficerResponse deactivateOfficer(String id);
}
