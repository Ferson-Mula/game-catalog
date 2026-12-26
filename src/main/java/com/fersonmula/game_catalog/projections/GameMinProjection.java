package com.fersonmula.game_catalog.projections;

public interface GameMinProjection {

    Long getId();
    String getTitle();
    Integer getYear();
    String getImgUrl();
    String getShortDescription(   );
    Integer getPosition();

}
