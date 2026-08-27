package com.resq.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(classes = ConfigServerApplication.class, properties = {
    "eureka.client.register-with-eureka=false",
    "eureka.client.fetch-registry=false"
})

@ActiveProfiles("native")
class ConfigServerApplicationTests {

    @Test
    void contextLoads() {
    }
}
