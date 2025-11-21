package com.example.mockauth.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {
    private String type;
    private String clid;
    private String sec;
    private String bank_id;
    private String username;
    private String password;
}
