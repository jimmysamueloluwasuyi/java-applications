package com.lastma.services;

import com.lastma.data.repositories.DriverRepository;
import com.lastma.dtos.request.LoginDriverRequest;
import com.lastma.dtos.request.RegisterDriverRequest;
import com.lastma.dtos.response.RegisterDriverResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class DriverServiceImplTest {

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private DriverService driverService;

    @BeforeEach
    public void setup() {
        driverRepository.deleteAll();
    }

    @Test
    public void testThatWhenIRegisterDriver_DriverIsSaved() {
        assertEquals(0, driverRepository.count());
        RegisterDriverRequest request = new RegisterDriverRequest();
        String fullName = "New Driver";
        String email = "d@email.com";
        String phoneNumber = "123456789";
        String password = "12345";
        request.setFullName(fullName);
        request.setEmail(email);
        request.setPhoneNumber(phoneNumber);
        request.setPassword(password);
        driverService.registerDriver(request);
        assertEquals(1, driverRepository.count());
    }

    @Test
    public void testThatWhenIRegisterDriver_DriverIsReturnedCorrectly() {
        RegisterDriverRequest request = new RegisterDriverRequest();
        String fullName = "New Driver";
        String email = "d@email.com";
        String phoneNumber = "123456789";
        String password = "12345";
        request.setFullName(fullName);
        request.setEmail(email);
        request.setPhoneNumber(phoneNumber);
        request.setPassword(password);
        RegisterDriverResponse registeredDriver = driverService.registerDriver(request);
        assertEquals(fullName, registeredDriver.getFullName());
    }

    @Test
    public void testThatWhenIRegisterDriverWithSameEmail_ThrowsException() {
        RegisterDriverRequest request = new RegisterDriverRequest();
        String fullName = "New Driver";
        String email = "d@email.com";
        String phoneNumber = "123456789";
        String password = "12345";
        request.setFullName(fullName);
        request.setEmail(email);
        request.setPhoneNumber(phoneNumber);
        request.setPassword(password);
        driverService.registerDriver(request);

        RegisterDriverRequest secondRequest = new RegisterDriverRequest();
        String secondDriverFullName = "New Driver";
        String secondDriverEmail = "d@email.com";
        String secondDriverPhoneNumber = "0987654321";
        String secondDriverPassword = "54321";
        secondRequest.setFullName(secondDriverFullName);
        secondRequest.setEmail(secondDriverEmail);
        secondRequest.setPhoneNumber(secondDriverPhoneNumber);
        secondRequest.setPassword(secondDriverPassword);

        assertThrows(IllegalArgumentException.class, () -> driverService.registerDriver(secondRequest));
        assertEquals(1, driverRepository.count());
    }

    @Test
    public void testThatWhenIRegisterDriverWithDifferentEmailSucceeds_AndDriverIsSaved() {
        RegisterDriverRequest request = new RegisterDriverRequest();
        String fullName = "New Driver";
        String email = "d@email.com";
        String phoneNumber = "123456789";
        String password = "12345";
        request.setFullName(fullName);
        request.setEmail(email);
        request.setPhoneNumber(phoneNumber);
        request.setPassword(password);
        driverService.registerDriver(request);

        RegisterDriverRequest secondRequest = new RegisterDriverRequest();
        String secondDriverFullName = "New Driver";
        String secondDriverEmail = "driver@email.com";
        String secondDriverPhoneNumber = "0987654321";
        String secondDriverPassword = "54321";
        secondRequest.setFullName(secondDriverFullName);
        secondRequest.setEmail(secondDriverEmail);
        secondRequest.setPhoneNumber(secondDriverPhoneNumber);
        secondRequest.setPassword(secondDriverPassword);
        driverService.registerDriver(secondRequest);

        assertEquals(2, driverRepository.count());
    }

    @Test
    public void testFindDriverByEmail_ReturnsDriver() {
        RegisterDriverRequest request = new RegisterDriverRequest();
        String fullName = "New Driver";
        String email = "d@email.com";
        String phoneNumber = "123456789";
        String password = "12345";
        request.setFullName(fullName);
        request.setEmail(email);
        request.setPhoneNumber(phoneNumber);
        request.setPassword(password);
        RegisterDriverResponse registered = driverService.registerDriver(request);

        RegisterDriverResponse found = driverService.findDriverByEmail("d@email.com");

        assertEquals(registered.getFullName(), found.getFullName());
        assertEquals(registered.getId(), found.getId());
    }

    @Test
    public void testFindDriverByEmail_WhenNotFound_ThrowsException() {
        assertThrows(IllegalArgumentException.class, ()-> driverService.findDriverByEmail("d@email.com"));
    }

    @Test
    public void testLoginDriverWithCorrectEmailAndPassword_Success() {
        assertEquals(0, driverRepository.count());
        RegisterDriverRequest request = new RegisterDriverRequest();
        String fullName = "New Driver";
        String email = "d@email.com";
        String phoneNumber = "123456789";
        String password = "12345";
        request.setFullName(fullName);
        request.setEmail(email);
        request.setPhoneNumber(phoneNumber);
        request.setPassword(password);
        driverService.registerDriver(request);

        LoginDriverRequest loginRequest = new LoginDriverRequest();
        loginRequest.setEmail("d@email.com");
        loginRequest.setPassword("12345");

        RegisterDriverResponse response = driverService.loginDriver(loginRequest);
        assertEquals("New Driver", response.getFullName());
    }

    @Test
    public void testLoginDriverWithWrongEmail_ThrowsException() {
        assertEquals(0, driverRepository.count());
        RegisterDriverRequest request = new RegisterDriverRequest();
        String fullName = "New Driver";
        String email = "d@email.com";
        String phoneNumber = "123456789";
        String password = "12345";
        request.setFullName(fullName);
        request.setEmail(email);
        request.setPhoneNumber(phoneNumber);
        request.setPassword(password);
        driverService.registerDriver(request);

        LoginDriverRequest loginRequest = new LoginDriverRequest();
        loginRequest.setEmail("daniel@email.com");
        loginRequest.setPassword("12345");

        assertThrows(IllegalArgumentException.class, ()-> driverService.loginDriver(loginRequest));
    }

    @Test
    public void testLoginDriverWithWrongPassword_ThrowsException() {
        assertEquals(0, driverRepository.count());
        RegisterDriverRequest request = new RegisterDriverRequest();
        String fullName = "New Driver";
        String email = "d@email.com";
        String phoneNumber = "123456789";
        String password = "12345";
        request.setFullName(fullName);
        request.setEmail(email);
        request.setPhoneNumber(phoneNumber);
        request.setPassword(password);
        driverService.registerDriver(request);

        LoginDriverRequest loginRequest = new LoginDriverRequest();
        loginRequest.setEmail("d@email.com");
        loginRequest.setPassword("5005");

        assertThrows(IllegalArgumentException.class, ()-> driverService.loginDriver(loginRequest));
    }


}