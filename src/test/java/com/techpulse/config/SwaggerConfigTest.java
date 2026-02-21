package com.techpulse.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;

import static org.junit.jupiter.api.Assertions.*;

class SwaggerConfigTest {

    private final ApplicationContextRunner contextRunner = new ApplicationContextRunner()
            .withUserConfiguration(SwaggerConfig.class);

    @Test
    void testSwaggerConfigBeanExists() {
        contextRunner.run(context -> {
            assertTrue(context.containsBean("userApi"));
            OpenAPI openAPI = context.getBean("userApi", OpenAPI.class);
            assertNotNull(openAPI);
        });
    }

    @Test
    void testOpenAPIConfiguration() {
        SwaggerConfig swaggerConfig = new SwaggerConfig();
        OpenAPI openAPI = swaggerConfig.userApi();

        assertNotNull(openAPI);
        assertNotNull(openAPI.getInfo());
        assertEquals("User Management API", openAPI.getInfo().getTitle());
        assertEquals("CRUD APIs using MyBatis + H2 + Java 21", openAPI.getInfo().getDescription());
        assertEquals("1.0", openAPI.getInfo().getVersion());
    }

    @Test
    void testOpenAPIInfoNotNull() {
        SwaggerConfig swaggerConfig = new SwaggerConfig();
        OpenAPI openAPI = swaggerConfig.userApi();

        assertNotNull(openAPI.getInfo());
        assertNotNull(openAPI.getInfo().getTitle());
        assertNotNull(openAPI.getInfo().getDescription());
        assertNotNull(openAPI.getInfo().getVersion());
    }

    @Test
    void testOpenAPITitle() {
        SwaggerConfig swaggerConfig = new SwaggerConfig();
        OpenAPI openAPI = swaggerConfig.userApi();

        assertEquals("User Management API", openAPI.getInfo().getTitle());
    }

    @Test
    void testOpenAPIDescription() {
        SwaggerConfig swaggerConfig = new SwaggerConfig();
        OpenAPI openAPI = swaggerConfig.userApi();

        assertEquals("CRUD APIs using MyBatis + H2 + Java 21", openAPI.getInfo().getDescription());
    }

    @Test
    void testOpenAPIVersion() {
        SwaggerConfig swaggerConfig = new SwaggerConfig();
        OpenAPI openAPI = swaggerConfig.userApi();

        assertEquals("1.0", openAPI.getInfo().getVersion());
    }

    @Test
    void testSwaggerConfigIsConfiguration() {
        assertTrue(SwaggerConfig.class.isAnnotationPresent(org.springframework.context.annotation.Configuration.class));
    }

    @Test
    void testUserApiMethodIsBean() {
        assertTrue(java.lang.reflect.Modifier.isPublic(
                SwaggerConfig.class.getMethods()[0].getModifiers()));
        assertTrue(SwaggerConfig.class.getMethods()[0].isAnnotationPresent(org.springframework.context.annotation.Bean.class));
    }
}
