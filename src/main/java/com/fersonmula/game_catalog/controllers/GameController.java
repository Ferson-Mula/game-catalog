package com.fersonmula.game_catalog.controllers;

import com.fersonmula.game_catalog.dto.GameDTO;
import com.fersonmula.game_catalog.dto.GameMinDTO;
import com.fersonmula.game_catalog.entities.Game;
import com.fersonmula.game_catalog.services.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/games")
public class GameController {

    @Autowired
    private GameService gameService;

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

}
