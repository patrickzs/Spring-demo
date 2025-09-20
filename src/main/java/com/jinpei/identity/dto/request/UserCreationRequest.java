package com.jinpei.identity.dto.request;

import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Data
public class UserCreationRequest {
    @Size(min = 3, max = 50, message = "Username must be at least 3 characters")
    private String username;
    @Size(min = 8, max = 50, message = "Username must be at least 3 characters")
    private String password;
    private String firstName;
    private String lastName;
    private LocalDate dob;
}
