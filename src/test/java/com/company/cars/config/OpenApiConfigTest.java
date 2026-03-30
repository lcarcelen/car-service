package com.company.cars.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class OpenApiConfigTest {

    @Autowired
    private OpenApiConfig openApiConfig;

    @Test
    void carServiceOpenAPI_shouldReturnOpenAPIInstance() {
        OpenAPI openAPI = openApiConfig.carServiceOpenAPI();
        assertNotNull(openAPI);
        assertNotNull(openAPI.getInfo());
    }
}
