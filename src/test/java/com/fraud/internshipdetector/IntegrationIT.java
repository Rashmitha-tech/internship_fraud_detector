package com.fraud.internshipdetector;

import com.fraud.internshipdetector.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("dev")
class IntegrationIT {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void companyCrud_persistsToDatabase() {
        String base = "http://localhost:" + port + "/api/company";

        User payload = new User();
        payload.setName("TestCo");
        payload.setEmail("testco@example.com");
        payload.setPassword("secret");

        ResponseEntity<User> postResp = restTemplate.postForEntity(base, payload, User.class);
        assertThat(postResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        User created = postResp.getBody();
        assertThat(created).isNotNull();
        assertThat(created.getId()).isNotNull();

        ResponseEntity<User[]> getResp = restTemplate.getForEntity(base, User[].class);
        assertThat(getResp.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(getResp.getBody()).extracting(User::getEmail).contains("testco@example.com");
    }
}
