package cz.cvut.fit.niadp.mvcgame.model;

import cz.cvut.fit.niadp.mvcgame.abstractfactory.GameObjectsFactoryA;
import cz.cvut.fit.niadp.mvcgame.abstractfactory.IGameObjectsFactory;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsCannon;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.a.CannonA;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.a.MissileA;
import cz.cvut.fit.niadp.mvcgame.strategy.IMovingStrategy;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.*;

public class CanonTest {
    IGameObjectsFactory gameObjectsFactory;
    AbsCannon cannon;

    @Before
    public void prepare() {
        gameObjectsFactory = Mockito.mock(GameObjectsFactoryA.class);
        IMovingStrategy movingStrategy = Mockito.mock(IMovingStrategy.class);
        Mockito.when(gameObjectsFactory.createMissile(Mockito.anyDouble(), Mockito.anyInt()))
                .thenReturn(new MissileA(new Position(1, 1), 0, 0, movingStrategy));
        cannon = new CannonA(new Position(0, 0), gameObjectsFactory);
    }

    @Test
    public void testShootingMode() {
        cannon.primitiveShoot();
        Assert.assertEquals(1, cannon.getMissilesFired());
        cannon.shoot();
        Assert.assertEquals(2, cannon.getMissilesFired());
        cannon.toggleShootingMode();
        cannon.shoot();
        Assert.assertEquals(4, cannon.getMissilesFired());
        cannon.toggleShootingMode();
        cannon.shoot();
        Assert.assertEquals(7, cannon.getMissilesFired());
        cannon.toggleShootingMode();
        cannon.shoot();
        Assert.assertEquals(8, cannon.getMissilesFired());
    }

    @Test
    public void testPower() {
        cannon.powerUp();
        Assert.assertEquals(INIT_POWER + POWER_STEP, cannon.getPower());
        cannon.powerDown();
        Assert.assertEquals(INIT_POWER, cannon.getPower());
    }

    @Test
    public void testMovement() {
        cannon.moveUp();
        Assert.assertEquals(-10, cannon.getPosition().getY());
        cannon.moveDown();
        Assert.assertEquals(0, cannon.getPosition().getY());
        cannon.aimUp();
        Assert.assertEquals(INIT_ANGLE - ANGLE_STEP, cannon.getAngle(), 0.001);
        cannon.aimDown();
        Assert.assertEquals(INIT_ANGLE, cannon.getAngle(), 0.001);
        Assert.assertEquals(4, cannon.getMoveCount());
    }
}