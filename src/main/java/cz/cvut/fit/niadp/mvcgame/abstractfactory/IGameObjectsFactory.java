package cz.cvut.fit.niadp.mvcgame.abstractfactory;

import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.*;

public interface IGameObjectsFactory {
    AbsCannon createCannon();
    AbsMissile createMissile(double initAngle, int initVelocity);
    AbsGameInfo createGameInfo();
    AbsEnemy createEnemy(Position position);
    AbsEnemy createStrongEnemy(Position position);
    AbsCollision createCollision(Position position);
}