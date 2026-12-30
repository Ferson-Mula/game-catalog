package com.fersonmula.game_catalog.controllers;

import com.fersonmula.game_catalog.dto.GameDTO;
import com.fersonmula.game_catalog.dto.GameMinDTO;
import com.fersonmula.game_catalog.entities.Game;
import com.fersonmula.game_catalog.services.GameService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/games")
public class GameController {


    private final GameService gameService;
    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping
    public List<GameMinDTO> findAll(){
        List<GameMinDTO> result = gameService.findAll();
        return result;
    }

    @GetMapping(value = "/{id}")
    public GameDTO findGameByID(@PathVariable Long id){
        GameDTO result = gameService.findGameById(id);
        return result;
    }

    @PostMapping
    public ResponseEntity<GameDTO> insert(@Valid @RequestBody GameDTO gameDTO){
        GameDTO result = gameService.insert(gameDTO);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(result.getId())
                .toUri();
        return ResponseEntity.created(location).body(result);
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<GameDTO> update(@Valid @PathVariable Long id, @RequestBody GameDTO gameDTO){
        GameDTO result = gameService.update(id, gameDTO);
        return ResponseEntity.ok().body(result);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        gameService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
