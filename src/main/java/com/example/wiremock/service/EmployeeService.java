package com.example.wiremock.service;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.wiremock.dto.EmployeeResponse;
import org.springframework.web.client.HttpClientErrorException;

@Service
public class EmployeeService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String BASE_URL = "http://localhost:8089/employee/";

    public EmployeeResponse getEmployeeById(String id) {
        try {
            return restTemplate.getForObject(BASE_URL + id, EmployeeResponse.class);
        } catch (HttpClientErrorException.NotFound ex) {
            return null;
        }
    }
}
