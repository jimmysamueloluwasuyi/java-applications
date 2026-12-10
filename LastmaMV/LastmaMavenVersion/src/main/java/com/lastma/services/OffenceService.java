package com.lastma.services;

import com.lastma.dtos.request.CreateOffenceRequest;
import com.lastma.dtos.response.OffenceResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface OffenceService {

    OffenceResponse createOffence(CreateOffenceRequest request);
    OffenceResponse findOffenceByCode(String code);
    List<OffenceResponse> getAllOffences();
}
