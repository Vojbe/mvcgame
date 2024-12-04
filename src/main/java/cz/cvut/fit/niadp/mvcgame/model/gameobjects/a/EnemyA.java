package cz.cvut.fit.niadp.mvcgame.model.gameobjects.a;

import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsEnemy;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameResources.ENEMY_A_RESOURCE;

public class EnemyA extends AbsEnemy {
    public EnemyA(Position position) {
        super(position);
    }

    @Override
    public String getImageResource() {
        return ENEMY_A_RESOURCE;
    }

    @Override
    public AbsEnemy copy() {
        return new EnemyA(getPosition());
    }
}