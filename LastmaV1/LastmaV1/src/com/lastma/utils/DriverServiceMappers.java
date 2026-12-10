package com.lastma.utils;

import com.lastma.data.models.Driver;
import com.lastma.dtos.request.RegisterDriverRequest;
import com.lastma.dtos.response.RegisterDriverResponse;

public class DriverServiceMappers {

    public static Driver map(RegisterDriverRequest request){
        Driver newDriver = new Driver();
        newDriver.setFullName(request.getFullName());
        newDriver.setEmail(request.getEmail());
        newDriver.setPassword(request.getPassword());
        newDriver.setPhoneNumber(request.getPhoneNumber());
        return newDriver;
    }

    public static RegisterDriverResponse mapRegistered(Driver driver){
        RegisterDriverResponse response = new RegisterDriverResponse();
        response.setFullName(driver.getFullName());
        response.setId(driver.getId());
        return  response;
    }
}
