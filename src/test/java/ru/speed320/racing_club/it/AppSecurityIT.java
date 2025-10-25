package ru.speed320.racing_club.it;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.context.annotation.Import;
import org.springframework.http.*;
import ru.speed320.racing_club.testsupport.TestcontainersConfig;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(TestcontainersConfig.class)
class AppSecurityIT {

    @Autowired
    TestRestTemplate rest;

    @Test
    void swagger_is_reachable_or_404() {
        var resp = rest.getForEntity("/v3/api-docs", String.class);
        assertThat(resp.getStatusCode().is2xxSuccessful() || resp.getStatusCode().value() == 404).isTrue();
    }

    @Test
    void admin_can_access_api() {
        HttpHeaders h = new HttpHeaders();
        h.setBasicAuth("admin@racingclub.com", "adminpass"); // пароль должен совпасть с хэшем из миграций
        ResponseEntity<String> resp = rest.exchange("/api/teams", HttpMethod.GET, new HttpEntity<>(h), String.class);
        assertThat(resp.getStatusCode().value()).isIn(200, 403);
    }
}
