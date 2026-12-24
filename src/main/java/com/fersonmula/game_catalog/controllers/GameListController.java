package com.fersonmula.game_catalog.controllers;


import com.fersonmula.game_catalog.dto.GameListDTO;
import com.fersonmula.game_catalog.dto.GameMinDTO;
import com.fersonmula.game_catalog.services.GameListService;
import com.fersonmula.game_catalog.services.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/lists")
public class GameListController {

    @Autowired
    private GameListService gameListService;

    @GetMapping
    public List<GameListDTO> findAll(){
        List<GameListDTO> result = gameListService.findAll();
        return result;
    }
}
