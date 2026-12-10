package com.lastma.dtos.request;

import lombok.Data;

@Data
public class LoginDriverRequest {

    private String email;
    private String password;
}
