package com.lastma.services;

import com.lastma.data.models.Offence;
import com.lastma.data.repositories.OffenceRepository;
import com.lastma.dtos.request.CreateOffenceRequest;
import com.lastma.dtos.response.OffenceResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.lastma.utils.OffenceServiceMappers.map;
import static com.lastma.utils.OffenceServiceMappers.mapResponse;

@Service
public class OffenceServiceImpl implements OffenceService {

    @Autowired
    private OffenceRepository offenceRepository;

    @Override
    public OffenceResponse createOffence(CreateOffenceRequest request) {
        if (offenceRepository.existsByCode(request.getCode())) {
            throw new IllegalArgumentException("Offence code already exists");
        }

        Offence offence = map(request);
        Offence savedOffence = offenceRepository.save(offence);
        return mapResponse(savedOffence);
    }

    @Override
    public OffenceResponse findOffenceByCode(String code) {
        Optional<Offence> result = offenceRepository.findByCode(code);
        if (result.isEmpty()) {
            throw new IllegalArgumentException("Offence not found");
        }
        return mapResponse(result.get());
    }

    @Override
    public List<OffenceResponse> getAllOffences() {
        List<Offence> offences = offenceRepository.findAll();
        List<OffenceResponse> responses = new ArrayList<>();
        for (Offence offence : offences) {
            responses.add(mapResponse(offence));
        }
        return responses;
    }
}
