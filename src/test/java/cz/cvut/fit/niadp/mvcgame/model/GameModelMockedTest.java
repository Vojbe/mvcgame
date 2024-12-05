package cz.cvut.fit.niadp.mvcgame.model;

import cz.cvut.fit.niadp.mvcgame.abstractfactory.GameObjectsFactoryA;
import cz.cvut.fit.niadp.mvcgame.abstractfactory.IGameObjectsFactory;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsMissile;
import org.junit.Assert;
import org.junit.Test;
import org.mockito.Mockito;

public class GameModelMockedTest {
    private static final double INIT_ANGLE = 0;
    private static final int INIT_VELOCITY = 0;
    private static final int CANNON_POS_X = 123;
    private static final int CANNON_POS_Y = 456;

    @Test
    public void createMissileTest() {
        GameModel model = Mockito.mock(GameModel.class);
        IGameObjectsFactory factory = new GameObjectsFactoryA(model);
        Mockito.when(model.getCannonPosition()).thenReturn(new Position(CANNON_POS_X, CANNON_POS_Y));
        AbsMissile missile = factory.createMissile(INIT_ANGLE, INIT_VELOCITY);
        Assert.assertEquals(CANNON_POS_X, missile.getPosition().getX());
        Assert.assertEquals(CANNON_POS_Y, missile.getPosition().getY());
    }
}