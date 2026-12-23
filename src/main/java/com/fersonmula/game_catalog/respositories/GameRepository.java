package com.fersonmula.game_catalog.respositories;

import com.fersonmula.game_catalog.entities.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {


}
