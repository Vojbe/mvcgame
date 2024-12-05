package cz.cvut.fit.niadp.mvcgame.model.gameobjects.a;

import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsEnemy;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsMissile;

import java.util.List;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameResources.ENEMY_A_STRONG_RESOURCE;
import static cz.cvut.fit.niadp.mvcgame.config.MvcGameResources.ENEMY_A_STRONG_RESOURCE_DMG;

public class EnemyStrongA extends AbsEnemy {
    private String imageResource;

    public EnemyStrongA(Position position) {
        super(position);
        imageResource = ENEMY_A_STRONG_RESOURCE;
    }

    @Override
    public int isDestroyed(List<AbsMissile> missiles) {
        return missiles.stream().anyMatch(missile ->
        {
            if (isHit(missile.getPosition())) {
                missile.getPosition().setX(-1);
                if (imageResource.equals(ENEMY_A_STRONG_RESOURCE)) {
                    imageResource = ENEMY_A_STRONG_RESOURCE_DMG;
                } else {
                    return imageResource.equals(ENEMY_A_STRONG_RESOURCE_DMG);
                }
            }
            return false;
        }) ? 500 : 0;
    }

    @Override
    public String getImageResource() {
        return imageResource;
    }

    @Override
    public AbsEnemy copy() {
        return new EnemyStrongA(getPosition());
    }
}
