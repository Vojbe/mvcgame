package cz.cvut.fit.niadp.mvcgame.model.gameobjects.a;

import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsEnemy;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsMissile;

import java.util.List;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameResources.ENEMY_A_RESOURCE;

public class EnemyA extends AbsEnemy {
    public EnemyA(Position position) {
        super(position);
    }

    @Override
    public int isDestroyed(List<AbsMissile> missiles) {
        return missiles.stream().anyMatch(missile ->
        {
            if (isHit(missile.getPosition())) {
                missile.getPosition().setX(-1);
                return true;
            }
            return false;
        }) ? 100 : 0;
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