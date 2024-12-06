package cz.cvut.fit.niadp.mvcgame.state;

import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsCannon;

public class RapidShootingMode implements IShootingMode {
    @Override
    public String getName() {
        return "Rapid";
    }

    @Override
    public void shoot(AbsCannon cannon) {
        cannon.powerUp();
        cannon.powerUp();
        cannon.primitiveShoot();
        cannon.powerDown();
        cannon.primitiveShoot();
        cannon.powerDown();
        cannon.primitiveShoot();
    }
}
