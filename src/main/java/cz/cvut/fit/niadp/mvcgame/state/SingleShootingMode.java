package cz.cvut.fit.niadp.mvcgame.state;

import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsCannon;

public class SingleShootingMode implements IShootingMode {
    @Override
    public String getName() {
        return "SingleShootingMode";
    }

    @Override
    public void shoot(AbsCannon cannon) {
        cannon.primitiveShoot();
    }
}