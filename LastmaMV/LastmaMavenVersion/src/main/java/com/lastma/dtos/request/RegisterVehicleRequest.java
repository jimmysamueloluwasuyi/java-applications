package com.lastma.dtos.request;

import com.lastma.data.enums.VehicleType;
import lombok.Data;

@Data
public class RegisterVehicleRequest {
    private String make;
    private String model;
    private String year;
    private VehicleType vehicleType;
    private String driverId;
    private String plateNumber;
    private String colour;
    private String registrationNumber;
}
