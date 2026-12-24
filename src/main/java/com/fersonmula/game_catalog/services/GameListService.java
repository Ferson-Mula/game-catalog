package com.fersonmula.game_catalog.services;

import com.fersonmula.game_catalog.dto.GameDTO;
import com.fersonmula.game_catalog.dto.GameListDTO;
import com.fersonmula.game_catalog.dto.GameMinDTO;
import com.fersonmula.game_catalog.entities.Game;
import com.fersonmula.game_catalog.entities.GameList;
import com.fersonmula.game_catalog.respositories.GameListRepository;
import com.fersonmula.game_catalog.respositories.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GameListService {

    @Autowired
    private GameListRepository gameListRepository;




    @Transactional(readOnly = true)
    public List<GameListDTO> findAll() {
        List<GameList> result = gameListRepository.findAll();
        List<GameListDTO> dto = result.stream().map(x -> new GameListDTO(x)).toList();
        return dto;
    }
}
