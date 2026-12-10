package com.lastma.controllers;

import com.lastma.dtos.request.RegisterVehicleRequest;
import com.lastma.dtos.response.ApiResponse;
import com.lastma.services.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Vehicle")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping("/Register")
    public ResponseEntity<?> registerVehicle(@RequestBody RegisterVehicleRequest request) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, vehicleService.registerVehicle(request)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/Plate")
    public ResponseEntity<?> findVehicleByPlateNumber(@RequestParam String plateNumber) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, vehicleService.findVehicleByPlateNumber(plateNumber)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/Registration")
    public ResponseEntity<?> findVehicleByRegistrationNumber(@RequestParam String registrationNumber) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, vehicleService.findVehicleByRegistrationNumber(registrationNumber)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/Driver")
    public ResponseEntity<?> findVehiclesByDriverId(@RequestParam String driverId) {
        try{
            return new ResponseEntity<>(new ApiResponse(true, vehicleService.findVehiclesByDriverId(driverId)), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/All")
    public ResponseEntity<?> getAllVehicles() {
        try{
            return new ResponseEntity<>(new ApiResponse(true, vehicleService.getAllVehicles()), HttpStatus.OK);
        }
        catch(Exception e){
            return new ResponseEntity<>(new ApiResponse(false, e.getMessage()), HttpStatus.BAD_REQUEST);
        }
    }

}
