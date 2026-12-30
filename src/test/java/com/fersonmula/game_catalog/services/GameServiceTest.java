package com.fersonmula.game_catalog.services;

import com.fersonmula.game_catalog.dto.GameDTO;
import com.fersonmula.game_catalog.entities.Game;
import com.fersonmula.game_catalog.repositories.BelongingRepository;
import com.fersonmula.game_catalog.repositories.GameRepository;
import com.fersonmula.game_catalog.services.exceptions.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GameServiceTest {

    @Mock
    private BelongingRepository belongingRepository;
    @Mock
    private GameRepository gameRepository;

    @InjectMocks
    private GameService gameService;

    @Test
    void findByIdShouldThrowWhenIdDoesNotExist() {
        // preparar: o repositório falso não encontra nada
        when(gameRepository.findById(999L)).thenReturn(Optional.empty());

        // executar e verificar: o service tem de lançar a excepção
        assertThrows(ResourceNotFoundException.class,
                () -> gameService.findGameById(999L));
    }

    @Test
    void findByIdShouldReturnDtoWhenIdExists() {
        // preparar
        Game game = new Game();
        game.setId(1L);
        game.setTitle("Hollow Knight");
        when(gameRepository.findById(1L)).thenReturn(Optional.of(game));

        // executar
        GameDTO result = gameService.findGameById(1L);

        // verificar
        assertEquals(1L, result.getId());
        assertEquals("Hollow Knight", result.getTitle());
    }


}
