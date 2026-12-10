package com.lastma.data.repositories;

import com.lastma.data.models.Vehicle;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface VehicleRepository extends MongoRepository<Vehicle, String> {
    boolean existsByPlateNumber(String plateNumber);
    boolean existsByRegistrationNumber(String registrationNumber);
    Optional<Vehicle> findByPlateNumber(String plateNumber);
    Optional<Vehicle> findByRegistrationNumber(String registrationNumber);
    List<Vehicle> findByDriverId(String driverId);
}
