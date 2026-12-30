package com.fersonmula.game_catalog.controllers;

import com.fersonmula.game_catalog.services.GameService;
import com.fersonmula.game_catalog.services.exceptions.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GameController.class)
class GameControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private GameService gameService;

    @Test
    void findByIdShouldReturn404WhenIdDoesNotExist() throws Exception {
        when(gameService.findGameById(999L))
                .thenThrow(new ResourceNotFoundException("Game not found: 999"));

        mockMvc.perform(get("/games/999"))
                .andExpect(status().isNotFound());
    }
}