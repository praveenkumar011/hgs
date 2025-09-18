package com.hgs.programmingtask.test;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import com.github.tomakehurst.wiremock.WireMockServer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;


import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class UserControllerSearchTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WireMockServer wireMockServer;

  /*  @BeforeEach
    void setupStub() {
        // Stub the external API
        wireMockServer.stubFor(get(urlEqualTo("/users?id=1"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withBody("[{\n" +
                                "  \"id\": 1,\n" +
                                "  \"name\": \"Leanne Graham\",\n" +
                                "  \"username\": \"Bret\",\n" +
                                "  \"email\": \"Sincere@april.biz\"\n" +
                                "}]")));
    }*/

    @BeforeEach
    void setupStub() {
        wireMockServer.stubFor(
                com.github.tomakehurst.wiremock.client.WireMock.get(
                        com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo("/users")
                )
        );
    }



    /*@Test
    void testSearchUsersByName() throws Exception {
        // First fetch users from the stubbed API
        mockMvc.perform(get("/users/fetch"))
                .andExpect(status().isOk());

        // Then search by name
        mockMvc.perform(get("/users/search")
                        .param("name", "Leanne")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Leanne Graham"))
                .andExpect(jsonPath("$[0].username").value("Bret"))
                .andExpect(jsonPath("$[0].email").value("Sincere@april.biz"));
    }*/
}
