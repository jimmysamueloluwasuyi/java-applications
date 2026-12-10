package com.lastma.services;

import com.lastma.data.models.Officer;
import com.lastma.data.repositories.OfficerRepository;
import com.lastma.dtos.request.LoginOfficerRequest;
import com.lastma.dtos.request.RegisterOfficerRequest;
import com.lastma.dtos.response.OfficerResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.lastma.utils.OfficerServiceMappers.map;
import static com.lastma.utils.OfficerServiceMappers.mapResponse;

@Service
public class OfficerServiceImpl implements OfficerService {

    @Autowired
    private OfficerRepository officerRepository;

    @Override
    public OfficerResponse registerOfficer(RegisterOfficerRequest request) {
        if (officerRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        if (officerRepository.existsByOfficerNumber(request.getOfficerNumber())) {
            throw new IllegalArgumentException("Officer number already exists");
        }

        Officer newOfficer = map(request);
        Officer savedOfficer = officerRepository.save(newOfficer);
        return mapResponse(savedOfficer);
    }

    @Override
    public OfficerResponse loginOfficer(LoginOfficerRequest request) {
        Optional<Officer> result;
        if (request.getOfficerNumber() != null && !request.getOfficerNumber().isBlank()) {
            result = officerRepository.findByOfficerNumber(request.getOfficerNumber());
        } else {
            result = officerRepository.findByEmail(request.getEmail());
        }

        if (result.isEmpty()) {
            throw new IllegalArgumentException("Invalid officer credentials");
        }

        Officer officer = result.get();
        if (request.getPassword() == null || !request.getPassword().equals(officer.getPassword())) {
            throw new IllegalArgumentException("Invalid officer credentials");
        }
        if (!officer.isActive()) {
            throw new IllegalArgumentException("Officer is not active");
        }

        return mapResponse(officer);
    }

    @Override
    public OfficerResponse findOfficerByNumber(String officerNumber) {
        Optional<Officer> result = officerRepository.findByOfficerNumber(officerNumber);
        if (result.isEmpty()) {
            throw new IllegalArgumentException("Officer not found");
        }
        return mapResponse(result.get());
    }

    @Override
    public List<OfficerResponse> getAllOfficers() {
        List<Officer> officers = officerRepository.findAll();
        List<OfficerResponse> responses = new ArrayList<>();
        for (Officer officer : officers) {
            responses.add(mapResponse(officer));
        }
        return responses;
    }

    @Override
    public OfficerResponse deactivateOfficer(String id) {
        Optional<Officer> result = officerRepository.findById(id);
        if (result.isEmpty()) {
            throw new IllegalArgumentException("Officer not found");
        }
        Officer officer = result.get();
        officer.setActive(false);
        return mapResponse(officerRepository.save(officer));
    }
}
