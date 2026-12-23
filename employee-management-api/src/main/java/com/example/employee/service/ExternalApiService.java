
package com.example.employee.service;

import com.example.employee.dto.ExternalUserDto;
import com.example.employee.exception.ExternalApiException;
import com.example.employee.exception.ExternalApiTimeoutException;

import java.net.SocketTimeoutException;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.JdkClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

@Service
public class ExternalApiService {

    private final RestClient restClient;

    // Constructor used by Spring Boot
    @Autowired
    public ExternalApiService(
            RestClient.Builder builder,
            @Value("${external.api.base-url}") String baseUrl) {

        HttpClient httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5))
                .build();

        JdkClientHttpRequestFactory requestFactory =
                new JdkClientHttpRequestFactory(httpClient);

        requestFactory.setReadTimeout(Duration.ofSeconds(10));

        this.restClient = builder
                .baseUrl(baseUrl)
                .requestFactory(requestFactory)
                .build();
    }

    // Constructor used for unit testing
    ExternalApiService(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<ExternalUserDto> getExternalUsers() {

        try {

            List<ExternalUserDto> users = restClient.get()
                    .uri("/users")
                    .retrieve()
                    .onStatus(HttpStatusCode::isError,
                            (request, response) -> {
                                throw new ExternalApiException(
                                        "External API returned error: "
                                                + response.getStatusCode()
                                );
                            })
                    .body(new ParameterizedTypeReference<
                            List<ExternalUserDto>>() {});

            if (users == null || users.isEmpty()) {
                throw new ExternalApiException(
                        "External API returned no users"
                );
            }

            for (ExternalUserDto user : users) {

                if (user == null
                        || user.getId() == null
                        || user.getName() == null
                        || user.getName().isBlank()
                        || user.getEmail() == null
                        || user.getEmail().isBlank()) {

                    throw new ExternalApiException(
                            "External API returned invalid user data"
                    );
                }
            }

            return users;

        } catch (ResourceAccessException ex) {

            if (hasTimeoutCause(ex)) {
                throw new ExternalApiTimeoutException(
                        "External API request timed out", ex
                );
            }

            throw new ExternalApiException(
                    "Unable to connect to external API", ex
            );

        } catch (ExternalApiException ex) {

            throw ex;

        } catch (Exception ex) {

            throw new ExternalApiException(
                    "Unexpected error while calling external API", ex
            );
        }
    }

    public ExternalUserDto getExternalUser(Integer id) {

        try {

            ExternalUserDto user = restClient.get()
                    .uri("/users/{id}", id)
                    .retrieve()
                    .onStatus(HttpStatusCode::isError,
                            (request, response) -> {
                                throw new ExternalApiException(
                                        "External API returned error: "
                                                + response.getStatusCode()
                                );
                            })
                    .body(ExternalUserDto.class);

            if (user == null
                    || user.getId() == null
                    || user.getName() == null
                    || user.getName().isBlank()
                    || user.getEmail() == null
                    || user.getEmail().isBlank()) {

                throw new ExternalApiException(
                        "External API returned invalid user data"
                );
            }

            return user;

        } catch (ResourceAccessException ex) {

            if (hasTimeoutCause(ex)) {
                throw new ExternalApiTimeoutException(
                        "External API request timed out", ex
                );
            }

            throw new ExternalApiException(
                    "Unable to connect to external API", ex
            );

        } catch (ExternalApiException ex) {

            throw ex;

        } catch (Exception ex) {

            throw new ExternalApiException(
                    "Unexpected error while fetching external user", ex
            );
        }
    }

    private boolean hasTimeoutCause(Throwable ex) {

        Throwable cause = ex;

        while (cause != null) {

            if (cause instanceof SocketTimeoutException) {
                return true;
            }

            cause = cause.getCause();
        }

        return false;
    }
}
