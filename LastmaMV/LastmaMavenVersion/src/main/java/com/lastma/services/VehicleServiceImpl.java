package com.lastma.services;

import com.lastma.data.models.Vehicle;
import com.lastma.data.repositories.DriverRepository;
import com.lastma.data.repositories.VehicleRepository;
import com.lastma.dtos.request.RegisterVehicleRequest;
import com.lastma.dtos.response.VehicleResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.lastma.utils.VehicleServiceMappers.map;
import static com.lastma.utils.VehicleServiceMappers.mapResponse;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private DriverRepository driverRepository;

    @Override
    public VehicleResponse registerVehicle(RegisterVehicleRequest request) {
        if (!driverRepository.existsById(request.getDriverId())) {
            throw new IllegalArgumentException("Driver not found");
        }
        if (vehicleRepository.existsByPlateNumber(request.getPlateNumber())) {
            throw new IllegalArgumentException("Plate number already exists");
        }
        if (vehicleRepository.existsByRegistrationNumber(request.getRegistrationNumber())) {
            throw new IllegalArgumentException("Registration number already exists");
        }

        Vehicle newVehicle = map(request);
        Vehicle savedVehicle = vehicleRepository.save(newVehicle);
        return mapResponse(savedVehicle);
    }

    @Override
    public VehicleResponse findVehicleByPlateNumber(String plateNumber) {
        Optional<Vehicle> result = vehicleRepository.findByPlateNumber(plateNumber);
        if (result.isEmpty()) {
            throw new IllegalArgumentException("Vehicle not found");
        }
        return mapResponse(result.get());
    }

    @Override
    public VehicleResponse findVehicleByRegistrationNumber(String registrationNumber) {
        Optional<Vehicle> result = vehicleRepository.findByRegistrationNumber(registrationNumber);
        if (result.isEmpty()) {
            throw new IllegalArgumentException("Vehicle not found");
        }
        return mapResponse(result.get());
    }

    @Override
    public List<VehicleResponse> findVehiclesByDriverId(String driverId) {
        List<Vehicle> vehicles = vehicleRepository.findByDriverId(driverId);
        List<VehicleResponse> responses = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            responses.add(mapResponse(vehicle));
        }
        return responses;
    }

    @Override
    public List<VehicleResponse> getAllVehicles() {
        List<Vehicle> vehicles = vehicleRepository.findAll();
        List<VehicleResponse> responses = new ArrayList<>();
        for (Vehicle vehicle : vehicles) {
            responses.add(mapResponse(vehicle));
        }
        return responses;
    }
}
