package com.lastma.services;

import com.lastma.dtos.request.RegisterVehicleRequest;
import com.lastma.dtos.response.VehicleResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface VehicleService {

    VehicleResponse registerVehicle(RegisterVehicleRequest request);
    VehicleResponse findVehicleByPlateNumber(String plateNumber);
    VehicleResponse findVehicleByRegistrationNumber(String registrationNumber);
    List<VehicleResponse> findVehiclesByDriverId(String driverId);
    List<VehicleResponse> getAllVehicles();
}
