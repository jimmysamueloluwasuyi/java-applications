package com.lastma.services;

import com.lastma.data.repositories.OfficerRepository;
import com.lastma.dtos.request.LoginOfficerRequest;
import com.lastma.dtos.request.RegisterOfficerRequest;
import com.lastma.dtos.response.OfficerResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class OfficerServiceImplTest {

    @Autowired
    private OfficerRepository officerRepository;

    @Autowired
    private OfficerService officerService;

    @BeforeEach
    public void setup() {
        officerRepository.deleteAll();
    }

    @Test
    public void testThatWhenIRegisterOfficer_OfficerIsSaved() {
        assertEquals(0, officerRepository.count());
        RegisterOfficerRequest request = new RegisterOfficerRequest();
        request.setFullName("Officer Ade");
        request.setEmail("ade@lastma.com");
        request.setOfficerNumber("LST-001");
        request.setPhoneNumber("08012345678");
        request.setPassword("12345");

        OfficerResponse response = officerService.registerOfficer(request);
        assertEquals(1, officerRepository.count());
        assertEquals("Officer Ade", response.getFullName());
    }

    @Test
    public void testThatWhenIRegisterOfficerWithSameOfficerNumber_ThrowsException() {
        RegisterOfficerRequest request = new RegisterOfficerRequest();
        request.setFullName("Officer Ade");
        request.setEmail("ade@lastma.com");
        request.setOfficerNumber("LST-001");
        request.setPhoneNumber("08012345678");
        request.setPassword("12345");
        officerService.registerOfficer(request);

        RegisterOfficerRequest secondRequest = new RegisterOfficerRequest();
        secondRequest.setFullName("Officer Bola");
        secondRequest.setEmail("bola@lastma.com");
        secondRequest.setOfficerNumber("LST-001");
        secondRequest.setPhoneNumber("08087654321");
        secondRequest.setPassword("54321");

        assertThrows(IllegalArgumentException.class, () -> officerService.registerOfficer(secondRequest));
    }

    @Test
    public void testLoginOfficerWithCorrectCredentials_Success() {
        RegisterOfficerRequest request = new RegisterOfficerRequest();
        request.setFullName("Officer Ade");
        request.setEmail("ade@lastma.com");
        request.setOfficerNumber("LST-001");
        request.setPhoneNumber("08012345678");
        request.setPassword("12345");
        officerService.registerOfficer(request);

        LoginOfficerRequest loginRequest = new LoginOfficerRequest();
        loginRequest.setOfficerNumber("LST-001");
        loginRequest.setPassword("12345");

        OfficerResponse response = officerService.loginOfficer(loginRequest);
        assertEquals("Officer Ade", response.getFullName());
    }

    @Test
    public void testLoginOfficerWithWrongPassword_ThrowsException() {
        RegisterOfficerRequest request = new RegisterOfficerRequest();
        request.setFullName("Officer Ade");
        request.setEmail("ade@lastma.com");
        request.setOfficerNumber("LST-001");
        request.setPhoneNumber("08012345678");
        request.setPassword("12345");
        officerService.registerOfficer(request);

        LoginOfficerRequest loginRequest = new LoginOfficerRequest();
        loginRequest.setOfficerNumber("LST-001");
        loginRequest.setPassword("wrong");

        assertThrows(IllegalArgumentException.class, () -> officerService.loginOfficer(loginRequest));
    }
}
