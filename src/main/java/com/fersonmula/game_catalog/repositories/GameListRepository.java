package com.fersonmula.game_catalog.repositories;

import com.fersonmula.game_catalog.entities.GameList;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameListRepository extends JpaRepository<GameList, Long> {


}
