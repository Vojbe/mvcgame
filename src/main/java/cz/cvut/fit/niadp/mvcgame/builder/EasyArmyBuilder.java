package cz.cvut.fit.niadp.mvcgame.builder;

import cz.cvut.fit.niadp.mvcgame.abstractfactory.IGameObjectsFactory;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.BIG_ENEMY_GROUP_SIZE;
import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.SMALL_ENEMY_GROUP_SIZE;

public class EasyArmyBuilder extends AbsArmyBuilder {
    public EasyArmyBuilder(IGameObjectsFactory gameObjectsFactory) {
        super(gameObjectsFactory);
    }

    @Override
    public void addNormal() {
        for (int i = 0; i < BIG_ENEMY_GROUP_SIZE; i++) {
            army.add(gameObjectsFactory.createEnemy(getRandomPosition()));
        }
    }

    @Override
    public void addStrong() {
        for (int i = 0; i < SMALL_ENEMY_GROUP_SIZE; i++) {
            army.add(gameObjectsFactory.createStrongEnemy(getRandomPosition()));
        }
    }
}