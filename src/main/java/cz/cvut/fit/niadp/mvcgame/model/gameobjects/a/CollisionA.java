package cz.cvut.fit.niadp.mvcgame.model.gameobjects.a;

import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsCollision;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameResources.COLLISION_A_RESOURCE;

public class CollisionA extends AbsCollision {
    public CollisionA(Position position) {
        super(position);
    }

    @Override
    public String getImageResource() {
        return COLLISION_A_RESOURCE;
    }

    @Override
    public CollisionA copy() {
        return new CollisionA(getPosition());
    }
}