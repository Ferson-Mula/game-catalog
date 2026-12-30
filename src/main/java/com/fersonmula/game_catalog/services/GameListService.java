package com.fersonmula.game_catalog.services;

import com.fersonmula.game_catalog.dto.GameListDTO;
import com.fersonmula.game_catalog.entities.GameList;
import com.fersonmula.game_catalog.projections.GameMinProjection;
import com.fersonmula.game_catalog.repositories.BelongingRepository;
import com.fersonmula.game_catalog.repositories.GameListRepository;
import com.fersonmula.game_catalog.repositories.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class GameListService {


    private final GameListRepository gameListRepository;


    private final GameRepository gameRepository;


    private final BelongingRepository belongingRepository;

    public GameListService(GameListRepository gameListRepository, GameRepository gameRepository, BelongingRepository belongingRepository) {
        this.gameListRepository = gameListRepository;
        this.gameRepository = gameRepository;
        this.belongingRepository = belongingRepository;
    }

    @Transactional(readOnly = true)
    public List<GameListDTO> findAll() {
        List<GameList> result = gameListRepository.findAll();
        List<GameListDTO> dto = result.stream().map(x -> new GameListDTO(x)).toList();
        return dto;
    }

    @Transactional
    public void move(Long listId, int sourceIndex, int destinationIndex) {


        List<GameMinProjection> list = new ArrayList<>(gameRepository.searchByList(listId));
        GameMinProjection obj = list.remove(sourceIndex);
        list.add(destinationIndex, obj);
        for(int i = 0; i<list.size(); i++) {
            belongingRepository.updatePosition(listId, list.get(i).getId(),i);
        }

    }
}
