package com.lastma.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class Officer {

    private String fullName;
    private String email;
    private String officerNumber;
    @Id
    public String id;
    private String phoneNumber;
    private boolean isActive = true;
    private String password;
}
