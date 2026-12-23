
package com.example.employee.service;

import com.example.employee.dto.ExternalUserDto;
import com.example.employee.exception.ExternalApiException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.*;
import static org.springframework.test.web.client.response.MockRestResponseCreators.*;

class ExternalApiServiceTest {

    private ExternalApiService externalApiService;

    private MockRestServiceServer mockServer;

    @BeforeEach
    void setUp() {

        RestClient.Builder builder = RestClient.builder()
                .baseUrl("https://jsonplaceholder.typicode.com");

        mockServer = MockRestServiceServer.bindTo(builder).build();

        RestClient restClient = builder.build();

        externalApiService = new ExternalApiService(restClient);
    }

    // Test 1: Fetch all users successfully
    @Test
    void testGetExternalUsers() {

        mockServer.expect(requestTo(
                "https://jsonplaceholder.typicode.com/users"))
                .andRespond(withSuccess("""
                    [
                        {
                            "id": 1,
                            "name": "Leanne Graham",
                            "username": "Bret",
                            "email": "sincere@example.com"
                        },
                        {
                            "id": 2,
                            "name": "Ervin Howell",
                            "username": "Antonette",
                            "email": "ervin@example.com"
                        }
                    ]
                    """, MediaType.APPLICATION_JSON));

        List<ExternalUserDto> users =
                externalApiService.getExternalUsers();

        assertNotNull(users);
        assertEquals(2, users.size());
        assertEquals("Leanne Graham", users.get(0).getName());

        mockServer.verify();
    }

    // Test 2: Fetch a single user successfully
    @Test
    void testGetExternalUser() {

        mockServer.expect(requestTo(
                "https://jsonplaceholder.typicode.com/users/1"))
                .andRespond(withSuccess("""
                    {
                        "id": 1,
                        "name": "Leanne Graham",
                        "username": "Bret",
                        "email": "sincere@example.com"
                    }
                    """, MediaType.APPLICATION_JSON));

        ExternalUserDto user =
                externalApiService.getExternalUser(1);

        assertNotNull(user);
        assertEquals(1, user.getId());
        assertEquals("Leanne Graham", user.getName());

        mockServer.verify();
    }

    // Test 3: Empty user list
    @Test
    void testGetExternalUsersEmptyResponse() {

        mockServer.expect(requestTo(
                "https://jsonplaceholder.typicode.com/users"))
                .andRespond(withSuccess(
                        "[]", MediaType.APPLICATION_JSON));

        assertThrows(
                ExternalApiException.class,
                () -> externalApiService.getExternalUsers()
        );

        mockServer.verify();
    }

    // Test 4: Invalid user data
    @Test
    void testGetExternalUserInvalidData() {

        mockServer.expect(requestTo(
                "https://jsonplaceholder.typicode.com/users/1"))
                .andRespond(withSuccess("""
                    {
                        "id": 1,
                        "name": "",
                        "username": "Bret",
                        "email": "sincere@example.com"
                    }
                    """, MediaType.APPLICATION_JSON));

        assertThrows(
                ExternalApiException.class,
                () -> externalApiService.getExternalUser(1)
        );

        mockServer.verify();
    }

    // Test 5: External API returns HTTP 500
    @Test
    void testGetExternalUsersServerError() {

        mockServer.expect(requestTo(
                "https://jsonplaceholder.typicode.com/users"))
                .andRespond(withServerError());

        assertThrows(
                ExternalApiException.class,
                () -> externalApiService.getExternalUsers()
        );

        mockServer.verify();
    }
}
