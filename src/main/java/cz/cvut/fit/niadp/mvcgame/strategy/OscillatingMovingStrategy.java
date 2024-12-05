package cz.cvut.fit.niadp.mvcgame.strategy;

import cz.cvut.fit.niadp.mvcgame.model.Vector;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsMissile;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.MAGIC_TIME_CONST;

public class OscillatingMovingStrategy implements IMovingStrategy{
    @Override
    public void updatePosition(AbsMissile missile) {
        long time = missile.getAge() / MAGIC_TIME_CONST;
        int dX = (int) (missile.getInitVelocity() * time * Math.cos(missile.getInitAngle()));
        int dY = (int) (10 * time * Math.sin(time));
        missile.move(new Vector(dX, dY));
    }

    @Override
    public String getName() {
        return "Oscillating";
    }
}
