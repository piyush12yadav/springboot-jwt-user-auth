package com.piyush.backendCrudOperation.dto;

import com.piyush.backendCrudOperation.Enum.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String fullName;
    private String username;
    private String email;
    private String password;
    private Role role;
}
