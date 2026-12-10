package com.lastma.services;

import com.lastma.data.enums.VehicleType;
import com.lastma.data.repositories.DriverRepository;
import com.lastma.data.repositories.VehicleRepository;
import com.lastma.dtos.request.RegisterDriverRequest;
import com.lastma.dtos.request.RegisterVehicleRequest;
import com.lastma.dtos.response.RegisterDriverResponse;
import com.lastma.dtos.response.VehicleResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class VehicleServiceImplTest {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private DriverRepository driverRepository;

    @Autowired
    private VehicleService vehicleService;

    @Autowired
    private DriverService driverService;

    @BeforeEach
    public void setup() {
        vehicleRepository.deleteAll();
        driverRepository.deleteAll();
    }

    @Test
    public void testThatWhenIRegisterVehicle_VehicleIsSaved() {
        RegisterDriverRequest driverRequest = new RegisterDriverRequest();
        driverRequest.setFullName("New Driver");
        driverRequest.setEmail("d@email.com");
        driverRequest.setPhoneNumber("123456789");
        driverRequest.setPassword("12345");
        RegisterDriverResponse driver = driverService.registerDriver(driverRequest);

        RegisterVehicleRequest request = new RegisterVehicleRequest();
        request.setMake("Toyota");
        request.setModel("Corolla");
        request.setYear("2020");
        request.setVehicleType(VehicleType.CAR);
        request.setDriverId(driver.getId());
        request.setPlateNumber("LSD-123AA");
        request.setColour("Black");
        request.setRegistrationNumber("REG-001");

        VehicleResponse response = vehicleService.registerVehicle(request);
        assertEquals(1, vehicleRepository.count());
        assertEquals("LSD-123AA", response.getPlateNumber());
    }

    @Test
    public void testThatWhenIRegisterVehicleWithDuplicatePlate_ThrowsException() {
        RegisterDriverRequest driverRequest = new RegisterDriverRequest();
        driverRequest.setFullName("New Driver");
        driverRequest.setEmail("d@email.com");
        driverRequest.setPhoneNumber("123456789");
        driverRequest.setPassword("12345");
        RegisterDriverResponse driver = driverService.registerDriver(driverRequest);

        RegisterVehicleRequest request = new RegisterVehicleRequest();
        request.setMake("Toyota");
        request.setModel("Corolla");
        request.setYear("2020");
        request.setVehicleType(VehicleType.CAR);
        request.setDriverId(driver.getId());
        request.setPlateNumber("LSD-123AA");
        request.setColour("Black");
        request.setRegistrationNumber("REG-001");
        vehicleService.registerVehicle(request);

        RegisterVehicleRequest secondRequest = new RegisterVehicleRequest();
        secondRequest.setMake("Honda");
        secondRequest.setModel("Civic");
        secondRequest.setYear("2021");
        secondRequest.setVehicleType(VehicleType.CAR);
        secondRequest.setDriverId(driver.getId());
        secondRequest.setPlateNumber("LSD-123AA");
        secondRequest.setColour("White");
        secondRequest.setRegistrationNumber("REG-002");

        assertThrows(IllegalArgumentException.class, () -> vehicleService.registerVehicle(secondRequest));
    }
}
