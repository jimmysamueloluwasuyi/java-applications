package com.lastma.services;

import com.lastma.data.models.Driver;
import com.lastma.data.repositories.DriverRepository;
import com.lastma.dtos.request.LoginDriverRequest;
import com.lastma.dtos.request.RegisterDriverRequest;
import com.lastma.dtos.response.RegisterDriverResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static com.lastma.utils.DriverServiceMappers.map;
import static com.lastma.utils.DriverServiceMappers.mapRegistered;

@Service
public class DriverServiceImpl implements DriverService {

    @Autowired
    private DriverRepository driverRepository;

    @Override
    public RegisterDriverResponse registerDriver(RegisterDriverRequest request) {

        if (driverRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        Driver newDriver = map(request);

        Driver driver = driverRepository.save(newDriver);

        return mapRegistered(driver);
    }

    @Override
    public RegisterDriverResponse findDriverByEmail(String email) {
        Optional<Driver> result = driverRepository.findByEmail(email);

        if (result.isEmpty()) {
            throw new IllegalArgumentException("Driver not found");
        }
        Driver driver = result.get();
        return mapRegistered(driver);
    }

    @Override
    public RegisterDriverResponse loginDriver(LoginDriverRequest request) {
        Optional<Driver> result = driverRepository.findByEmail(request.getEmail());

        if (result.isEmpty()) {
            throw new IllegalArgumentException("Invalid email or password");
        }
        Driver driver = result.get();

        if (request.getPassword() == null || !request.getPassword().equals(driver.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }

        return mapRegistered(driver);
    }
}
