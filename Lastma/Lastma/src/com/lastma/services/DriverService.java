package com.lastma.services;

import com.lastma.data.models.Driver;
import com.lastma.dtos.request.RegisterDriverRequest;
import com.lastma.dtos.response.RegisterDriverResponse;

public interface DriverService {

    RegisterDriverResponse registerDriver(RegisterDriverRequest request);
}
