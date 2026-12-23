
package com.example.employee.controller;

import com.example.employee.dto.ExternalUserDto;
import com.example.employee.service.ExternalApiService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/external-users")
public class ExternalUserController {

    private final ExternalApiService externalApiService;

    public ExternalUserController(ExternalApiService externalApiService) {
        this.externalApiService = externalApiService;
    }

    // Fetch all external users
    @GetMapping
    public List<ExternalUserDto> getExternalUsers() {
        return externalApiService.getExternalUsers();
    }

    // Fetch a single external user
    @GetMapping("/{id}")
    public ExternalUserDto getExternalUser(@PathVariable Integer id) {
        return externalApiService.getExternalUser(id);
    }
}
