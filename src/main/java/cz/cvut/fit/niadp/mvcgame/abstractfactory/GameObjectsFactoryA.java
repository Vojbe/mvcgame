package cz.cvut.fit.niadp.mvcgame.abstractfactory;

import cz.cvut.fit.niadp.mvcgame.model.IGameModel;
import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsCollision;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsEnemy;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsGameInfo;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.a.*;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.*;

public class GameObjectsFactoryA implements IGameObjectsFactory {
    private final IGameModel model;

    public GameObjectsFactoryA(IGameModel model) {
        this.model = model;
    }

    @Override
    public CannonA createCannon() {
        return new CannonA(new Position(CANNON_POS_X, CANNON_POS_Y), this);
    }

    @Override
    public MissileA createMissile(double initAngle, int initVelocity) {
        return new MissileA(
                new Position(model.getCannonPosition().getX(), model.getCannonPosition().getY()),
                initAngle,
                initVelocity,
                model.getMovingStrategy()
        );
    }

    @Override
    public AbsGameInfo createGameInfo() {
        return new GameInfoA(model);
    }

    @Override
    public AbsEnemy createEnemy(Position position) {
        return new EnemyA(position);
    }

    @Override
    public AbsEnemy createStrongEnemy(Position position) {
        return new EnemyStrongA(position);
    }

    @Override
    public AbsCollision createCollision(Position position) {
        return new CollisionA(position);
    }
}