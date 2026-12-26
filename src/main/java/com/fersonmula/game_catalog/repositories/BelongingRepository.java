package com.fersonmula.game_catalog.repositories;

import com.fersonmula.game_catalog.entities.Belonging;
import com.fersonmula.game_catalog.entities.BelongingPK;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BelongingRepository extends JpaRepository<Belonging, BelongingPK> {

    void deleteByIdGameId(Long gameId);
}