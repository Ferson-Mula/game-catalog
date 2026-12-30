package com.fersonmula.game_catalog.services;

import com.fersonmula.game_catalog.dto.GameDTO;
import com.fersonmula.game_catalog.dto.GameMinDTO;
import com.fersonmula.game_catalog.entities.Game;
import com.fersonmula.game_catalog.projections.GameMinProjection;
import com.fersonmula.game_catalog.repositories.BelongingRepository;
import com.fersonmula.game_catalog.repositories.GameRepository;
import com.fersonmula.game_catalog.services.exceptions.ResourceNotFoundException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GameService {


    private final GameRepository gameRepository;


    private final BelongingRepository belongingRepository;

    public GameService(GameRepository gameRepository, BelongingRepository belongingRepository) {
        this.gameRepository = gameRepository;
        this.belongingRepository = belongingRepository;
    }

    @Transactional(readOnly = true)
    public GameDTO findGameById(Long gameId)
    {
        Game result = gameRepository.findById(gameId).orElseThrow(() -> new ResourceNotFoundException("Game not found"+gameId));
        return new GameDTO(result);

    }

    @Transactional(readOnly = true)
    public List<GameMinDTO> findAll() {
       List<Game> result = gameRepository.findAll();
       List<GameMinDTO> dto = result.stream().map(x -> new GameMinDTO(x)).toList();
       return dto;
    }
    @Transactional(readOnly = true)
    public List<GameMinDTO>findByList(Long listId)
    {
        List<GameMinProjection> result = gameRepository.searchByList(listId);
        return result.stream().map(x -> new GameMinDTO(x)).toList();
    }

    @Transactional
    public GameDTO insert(GameDTO dto)
    {
        Game entity = new Game();
        BeanUtils.copyProperties(dto,entity,"id");
        entity = gameRepository.save(entity);
        return new GameDTO(entity);
    }

    @Transactional
    public GameDTO update(Long id, GameDTO dto)
    {
        Game entity = gameRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Game not found: "+id));
        BeanUtils.copyProperties(dto,entity,"id");
        entity = gameRepository.save(entity);
        return new GameDTO(entity);
    }

    @Transactional
    public void delete(Long id)
    {
        if (!gameRepository.existsById(id)) {
            throw new ResourceNotFoundException("Game not found: " + id);
        }
            belongingRepository.deleteByIdGameId(id);
            gameRepository.deleteById(id);

    }



}
