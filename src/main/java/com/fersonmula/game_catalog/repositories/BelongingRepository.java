package com.fersonmula.game_catalog.repositories;

import com.fersonmula.game_catalog.entities.Belonging;
import com.fersonmula.game_catalog.entities.BelongingPK;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

public interface BelongingRepository extends JpaRepository<Belonging, BelongingPK> {

    void deleteByIdGameId(Long gameId);
    @Modifying
    @Query(nativeQuery = true, value = """
    UPDATE tb_belonging
    SET position = :position
    WHERE game_list_id = :listId AND game_id = :gameId
    """)
    void updatePosition(Long listId, Long gameId, Integer position);


}