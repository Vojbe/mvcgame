package cz.cvut.fit.niadp.mvcgame.model.gameobjects.a;

import cz.cvut.fit.niadp.mvcgame.abstractfactory.IGameObjectsFactory;
import cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig;
import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.model.Vector;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsCannon;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsMissile;

public class CannonA extends AbsCannon {

    public CannonA(Position position, IGameObjectsFactory gameObjectsFactory) {
        this.position = position;
        this.gameObjectsFactory = gameObjectsFactory;
    }

    @Override
    public void moveUp() {
        move(new Vector(0, -1 * MvcGameConfig.MOVE_STEP));
    }

    @Override
    public void moveDown() {
        move(new Vector(0, MvcGameConfig.MOVE_STEP));
    }

    @Override
    public AbsMissile shoot() {
        return gameObjectsFactory.createMissile();
    }
}