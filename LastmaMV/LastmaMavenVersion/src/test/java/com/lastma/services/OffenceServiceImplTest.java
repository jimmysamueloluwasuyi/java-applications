package com.lastma.services;

import com.lastma.data.enums.ViolationType;
import com.lastma.data.repositories.OffenceRepository;
import com.lastma.dtos.request.CreateOffenceRequest;
import com.lastma.dtos.response.OffenceResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class OffenceServiceImplTest {

    @Autowired
    private OffenceRepository offenceRepository;

    @Autowired
    private OffenceService offenceService;

    @BeforeEach
    public void setup() {
        offenceRepository.deleteAll();
    }

    @Test
    public void testThatWhenICreateOffence_OffenceIsSaved() {
        CreateOffenceRequest request = new CreateOffenceRequest();
        request.setCode("OFF-001");
        request.setName("Traffic Light Violation");
        request.setDescription("Driving past red light");
        request.setPenaltyPoints(4);
        request.setFirstOffenceFine(20000);
        request.setSubsequentOffenceFine(30000);
        request.setViolationType(ViolationType.TRAFFIC_LIGHT_VIOLATION);

        OffenceResponse response = offenceService.createOffence(request);
        assertEquals(1, offenceRepository.count());
        assertEquals("OFF-001", response.getCode());
    }

    @Test
    public void testThatWhenICreateOffenceWithDuplicateCode_ThrowsException() {
        CreateOffenceRequest request = new CreateOffenceRequest();
        request.setCode("OFF-001");
        request.setName("Traffic Light Violation");
        request.setPenaltyPoints(4);
        request.setFirstOffenceFine(20000);
        request.setSubsequentOffenceFine(30000);
        request.setViolationType(ViolationType.TRAFFIC_LIGHT_VIOLATION);
        offenceService.createOffence(request);

        assertThrows(IllegalArgumentException.class, () -> offenceService.createOffence(request));
    }
}
