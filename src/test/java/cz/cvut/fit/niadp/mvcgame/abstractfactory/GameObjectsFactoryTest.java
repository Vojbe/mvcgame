package cz.cvut.fit.niadp.mvcgame.abstractfactory;

import cz.cvut.fit.niadp.mvcgame.model.GameModel;
import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsCannon;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsEnemy;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.a.*;
import cz.cvut.fit.niadp.mvcgame.state.SingleShootingMode;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.*;
import static cz.cvut.fit.niadp.mvcgame.config.MvcGameResources.ENEMY_A_RESOURCE;
import static cz.cvut.fit.niadp.mvcgame.config.MvcGameResources.ENEMY_A_STRONG_RESOURCE;

public class GameObjectsFactoryTest {
    GameModel model;
    IGameObjectsFactory gameObjectsFactory;
    Position position;

    @Before
    public void prepare() {
        model = Mockito.mock(GameModel.class);
        gameObjectsFactory = new GameObjectsFactoryA(model);
        position = new Position(1, 1);
    }

    @Test
    public void testCreateCannon() {
        AbsCannon cannon = gameObjectsFactory.createCannon();
        Assert.assertTrue(cannon instanceof CannonA);
        Assert.assertTrue(cannon.getShootingMode() instanceof SingleShootingMode);
        Assert.assertEquals(INIT_ANGLE, cannon.getAngle(), 0.001);
        Assert.assertEquals(INIT_POWER, cannon.getPower());
        Assert.assertEquals(CANNON_POS_X, cannon.getPosition().getX());
        Assert.assertEquals(CANNON_POS_Y, cannon.getPosition().getY());
    }

    @Test
    public void testCreateGameInfo() {
        Assert.assertTrue(gameObjectsFactory.createGameInfo() instanceof GameInfoA);
    }

    @Test
    public void testCreateEnemies() {
        AbsEnemy enemy1 = gameObjectsFactory.createEnemy(position);
        AbsEnemy enemy2 = gameObjectsFactory.createStrongEnemy(position);
        Assert.assertTrue(enemy1 instanceof EnemyA);
        Assert.assertTrue(enemy2 instanceof EnemyStrongA);
        Assert.assertEquals(ENEMY_A_RESOURCE, enemy1.getImageResource());
        Assert.assertEquals(ENEMY_A_STRONG_RESOURCE, enemy2.getImageResource());
    }

    @Test
    public void testCreateCollision() {
        Assert.assertTrue(gameObjectsFactory.createCollision(position) instanceof CollisionA);
    }
}
