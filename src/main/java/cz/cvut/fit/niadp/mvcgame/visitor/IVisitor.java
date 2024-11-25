package cz.cvut.fit.niadp.mvcgame.visitor;

import cz.cvut.fit.niadp.mvcgame.model.gameobjects.*;

public interface IVisitor {
    void visitCannon(AbsCannon cannon);

    void visitMissile(AbsMissile missile);

    void visitGameInfo(AbsGameInfo gameInfo);

    void visitEnemy(AbsEnemy enemy);

    void visitCollision(AbsCollision collision);
}