package cz.cvut.fit.niadp.mvcgame.builder;

import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsEnemy;

import java.util.List;

public interface IArmyBuilder {
    void reset();
    void addNormal();
    void addStrong();
    List<AbsEnemy> getArmy();
}
