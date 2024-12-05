package cz.cvut.fit.niadp.mvcgame.builder;

import cz.cvut.fit.niadp.mvcgame.abstractfactory.GameObjectsFactoryA;
import cz.cvut.fit.niadp.mvcgame.abstractfactory.IGameObjectsFactory;
import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.a.EnemyA;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.a.EnemyStrongA;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.BIG_ENEMY_GROUP_SIZE;
import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.SMALL_ENEMY_GROUP_SIZE;

public class ArmyBuilderTest {
    IArmyBuilder armyBuilder;
    ArmyDirector armyDirector;
    IGameObjectsFactory gameObjectsFactory;

    @Before
    public void prepare() {
        gameObjectsFactory = Mockito.mock(GameObjectsFactoryA.class);
        Mockito.when(gameObjectsFactory.createEnemy(Mockito.any(Position.class))).thenReturn(new EnemyA(new Position(0, 0)));
        Mockito.when(gameObjectsFactory.createStrongEnemy(Mockito.any(Position.class))).thenReturn(new EnemyStrongA(new Position(0, 0)));
    }

    @Test
    public void testEasyArmyBuilder() {
        armyBuilder = new EasyArmyBuilder(gameObjectsFactory);
        armyDirector = new ArmyDirector(armyBuilder);
        armyDirector.makeArmy();
        Assert.assertEquals(BIG_ENEMY_GROUP_SIZE + SMALL_ENEMY_GROUP_SIZE, armyBuilder.getArmy().size());
        Assert.assertEquals(BIG_ENEMY_GROUP_SIZE, armyBuilder.getArmy().stream().filter(enemy -> enemy instanceof EnemyA).count());
        Assert.assertEquals(SMALL_ENEMY_GROUP_SIZE, armyBuilder.getArmy().stream().filter(enemy -> enemy instanceof EnemyStrongA).count());
    }

    @Test
    public void testHardArmyBuilder() {
        armyBuilder = new HardArmyBuilder(gameObjectsFactory);
        armyDirector = new ArmyDirector(armyBuilder);
        armyDirector.makeArmy();
        Assert.assertEquals(BIG_ENEMY_GROUP_SIZE + SMALL_ENEMY_GROUP_SIZE, armyBuilder.getArmy().size());
        Assert.assertEquals(BIG_ENEMY_GROUP_SIZE, armyBuilder.getArmy().stream().filter(enemy -> enemy instanceof EnemyStrongA).count());
        Assert.assertEquals(SMALL_ENEMY_GROUP_SIZE, armyBuilder.getArmy().stream().filter(enemy -> enemy instanceof EnemyA).count());
    }
}