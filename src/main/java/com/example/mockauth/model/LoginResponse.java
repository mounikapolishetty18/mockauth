package com.example.mockauth.model;

import lombok.Getter;
import lombok.Setter;
import java.util.Map;
import java.util.List;

@Getter
@Setter
public class LoginResponse {
    private String token_type;
    private String token;
    private int expires_in;
    private User user;
    private Status status;

    @Getter
    @Setter
    public static class User {
        private String userId;
        private String userType;
        private String typeOfAccounts;
        private String menuProfile;
    }

    @Getter
    @Setter
    public static class Status {
        private List<Map<String, String>> message;
    }
}
