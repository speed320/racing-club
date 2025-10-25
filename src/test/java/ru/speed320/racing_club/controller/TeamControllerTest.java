package ru.speed320.racing_club.controller;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import ru.speed320.racing_club.model.Team;
import ru.speed320.racing_club.service.TeamService;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.beans.factory.annotation.Autowired;

@WebMvcTest(TeamController.class)
class TeamControllerTest {

    @Autowired MockMvc mvc;
    @MockBean
    TeamService service;

    @Test
    @WithMockUser(roles = "ADMIN")
    void list_ok() throws Exception {
        Team t = new Team(); t.setId(1L); t.setName("Ferrari");
        when(service.list()).thenReturn(List.of(t));

        mvc.perform(get("/api/teams").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
    }
}
