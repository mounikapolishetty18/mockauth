package com.example.mockauth.service.impl;

import com.example.mockauth.constants.AuthConstants;
import com.example.mockauth.model.LoginResponse;
import com.example.mockauth.request.LoginRequest;
import com.example.mockauth.service.AuthService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.*;

@Service
public class AuthServiceImpl implements AuthService {

    @Override
    public LoginResponse login(LoginRequest request) {
        ObjectMapper mapper = new ObjectMapper();

        try {
            // Collect missing fields dynamically
            Map<String, String> missingFields = new LinkedHashMap<>();

            if (isEmpty(request.getType())) missingFields.put("type", "type is missing");
            if (isEmpty(request.getClid())) missingFields.put("clid", "clid is missing");
            if (isEmpty(request.getSec())) missingFields.put("sec", "sec is missing");
            if (isEmpty(request.getBank_id())) missingFields.put("bank_id", "bank_id is missing");
            if (isEmpty(request.getUsername())) missingFields.put("username", "username is missing");
            if (isEmpty(request.getPassword())) missingFields.put("password", "password is missing");
            if (isEmpty(AuthConstants.IP_ADDRESS)) missingFields.put("ip_address", "ip_address is missing");

            // If any field missing — build dynamic failure response
            if (!missingFields.isEmpty()) {
                LoginResponse failureResponse = new LoginResponse();
                LoginResponse.Status status = new LoginResponse.Status();

                List<Map<String, String>> messageList = new ArrayList<>();

                for (Map.Entry<String, String> entry : missingFields.entrySet()) {
                    Map<String, String> msg = new LinkedHashMap<>();
                    msg.put("message_TYPE", "BE");
                    msg.put("messageCode", "100");
                    msg.put("messageDesc", entry.getValue());
                    messageList.add(msg);
                }

                status.setMessage(messageList);
                failureResponse.setStatus(status);
                return failureResponse;
            }

            // Success (read from success.json)
            return mapper.readValue(
                    new ClassPathResource("success.json").getInputStream(),
                    LoginResponse.class
            );

        } catch (IOException e) {
            throw new RuntimeException("Error reading JSON files", e);
        }
    }

    private boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
