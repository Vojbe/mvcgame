package cz.cvut.fit.niadp.mvcgame.builder;

import cz.cvut.fit.niadp.mvcgame.abstractfactory.IGameObjectsFactory;
import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsEnemy;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.MAX_X;
import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.MAX_Y;

public abstract class AbsArmyBuilder implements IArmyBuilder {
    protected List<AbsEnemy> army;
    protected IGameObjectsFactory gameObjectsFactory;

    private static final SecureRandom RANDOM = new SecureRandom();

    protected AbsArmyBuilder(IGameObjectsFactory gameObjectsFactory) {
        this.gameObjectsFactory = gameObjectsFactory;
        this.army = new ArrayList<>();
    }

    protected Position getRandomPosition() {
        return new Position(RANDOM.nextInt(500, MAX_X - 200), RANDOM.nextInt(100, MAX_Y - 250));
    }

    @Override
    public void reset() {
        army = new ArrayList<>();
    }

    @Override
    public List<AbsEnemy> getArmy() {
        return army;
    }
}