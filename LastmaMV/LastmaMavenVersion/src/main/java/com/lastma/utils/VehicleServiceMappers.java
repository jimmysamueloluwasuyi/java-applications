package com.lastma.utils;

import com.lastma.data.models.Vehicle;
import com.lastma.dtos.request.RegisterVehicleRequest;
import com.lastma.dtos.response.VehicleResponse;

public class VehicleServiceMappers {

    public static Vehicle map(RegisterVehicleRequest request) {
        Vehicle vehicle = new Vehicle();
        vehicle.setMake(request.getMake());
        vehicle.setModel(request.getModel());
        vehicle.setYear(request.getYear());
        vehicle.setVehicleType(request.getVehicleType());
        vehicle.setDriverId(request.getDriverId());
        vehicle.setPlateNumber(request.getPlateNumber());
        vehicle.setColour(request.getColour());
        vehicle.setRegistrationNumber(request.getRegistrationNumber());
        return vehicle;
    }

    public static VehicleResponse mapResponse(Vehicle vehicle) {
        VehicleResponse response = new VehicleResponse();
        response.setId(vehicle.getId());
        response.setMake(vehicle.getMake());
        response.setModel(vehicle.getModel());
        response.setYear(vehicle.getYear());
        response.setVehicleType(vehicle.getVehicleType());
        response.setDriverId(vehicle.getDriverId());
        response.setPlateNumber(vehicle.getPlateNumber());
        response.setColour(vehicle.getColour());
        response.setRegistrationNumber(vehicle.getRegistrationNumber());
        return response;
    }
}
