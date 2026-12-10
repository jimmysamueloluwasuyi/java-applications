package com.lastma.services;

import com.lastma.data.models.Driver;
import com.lastma.data.repositories.DriverRepository;
import com.lastma.data.repositories.DriverRepositoryImpl;
import com.lastma.dtos.request.RegisterDriverRequest;
import com.lastma.dtos.response.RegisterDriverResponse;
import com.lastma.exceptions.DriverNotFoundException;

import static com.lastma.utils.DriverServiceMappers.map;
import static com.lastma.utils.DriverServiceMappers.mapRegistered;

public class DriverServiceImpl implements DriverService {
    private DriverRepository driverRepository = new DriverRepositoryImpl();

    @Override
    public RegisterDriverResponse registerDriver(RegisterDriverRequest request) {
        Driver newDriver = map(request);

        Driver driver = driverRepository.save(newDriver);

        return mapRegistered(driver);
    }
}

