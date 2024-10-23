package cz.cvut.fit.niadp.mvcgame.visitor;

import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsCannon;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsMissile;

public interface IVisitor {
    void visitCannon(AbsCannon cannon);

    void visitMissile(AbsMissile missile);
    // collisions, enemies, gameInfo, ...
}