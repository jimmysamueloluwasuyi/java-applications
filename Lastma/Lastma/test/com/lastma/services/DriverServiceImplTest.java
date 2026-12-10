package com.lastma.services;

import com.lastma.data.repositories.DriverRepository;
import com.lastma.data.repositories.DriverRepositoryImpl;
import com.lastma.dtos.request.RegisterDriverRequest;
import com.lastma.dtos.response.RegisterDriverResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DriverServiceImplTest {
    private DriverRepository driverRepository = new DriverRepositoryImpl();
    private DriverService driverService = new DriverServiceImpl();

    @Test
    public void testThatWhenIRegisterDriver_DriverIsSaved() {
        driverRepository.deleteAll();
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
        driverRepository.deleteAll();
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
}