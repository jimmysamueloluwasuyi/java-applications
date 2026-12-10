package com.lastma.dtos.request;

import lombok.Data;

@Data
public class RegisterDriverRequest {
    private String fullName;
    private String email;
    private String password;
    private String phoneNumber;
}
