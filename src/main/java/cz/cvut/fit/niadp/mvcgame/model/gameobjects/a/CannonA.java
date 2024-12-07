package cz.cvut.fit.niadp.mvcgame.model.gameobjects.a;

import cz.cvut.fit.niadp.mvcgame.abstractfactory.IGameObjectsFactory;
import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.model.Vector;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsCannon;
import cz.cvut.fit.niadp.mvcgame.model.gameobjects.AbsMissile;
import cz.cvut.fit.niadp.mvcgame.state.DoubleShootingMode;
import cz.cvut.fit.niadp.mvcgame.state.RapidShootingMode;
import cz.cvut.fit.niadp.mvcgame.state.SingleShootingMode;

import java.util.ArrayList;
import java.util.List;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.*;

public class CannonA extends AbsCannon {
    private final IGameObjectsFactory gameObjectsFactory;
    private final List<AbsMissile> shootingBatch;

    public CannonA(Position position, IGameObjectsFactory gameObjectsFactory) {
        this.position = position;
        this.gameObjectsFactory = gameObjectsFactory;
        angle = INIT_ANGLE;
        power = INIT_POWER;
        missilesFired = 0;
        moveCount = 0;
        shootingMode = SINGLE_SHOOTING_MODE;
        shootingBatch = new ArrayList<>();
    }

    private CannonA(CannonA cannonA) {
        this.position = new Position(cannonA.position.getX(), cannonA.position.getY());
        this.gameObjectsFactory = cannonA.gameObjectsFactory;
        angle = cannonA.angle;
        power = cannonA.power;
        missilesFired = cannonA.missilesFired;
        moveCount = cannonA.moveCount;
        shootingMode = cannonA.shootingMode;
        shootingBatch = new ArrayList<>();
    }

    @Override
    public void moveUp() {
        move(new Vector(0, -1 * MOVE_STEP));
        moveCount++;
    }

    @Override
    public void moveDown() {
        move(new Vector(0, MOVE_STEP));
        moveCount++;
    }

    @Override
    public List<AbsMissile> shoot() {
        shootingBatch.clear();
        shootingMode.shoot(this);
        return shootingBatch;
    }

    @Override
    public void primitiveShoot() {
        shootingBatch.add(gameObjectsFactory.createMissile(angle, power));
        missilesFired++;
    }

    @Override
    public void aimUp() {
        angle -= ANGLE_STEP;
        moveCount++;
    }

    @Override
    public void aimDown() {
        angle += ANGLE_STEP;
        moveCount++;
    }

    @Override
    public void powerUp() {
        power = Math.min(MAX_POWER, power + POWER_STEP);
    }

    @Override
    public void powerDown() {
        power = Math.max(MIN_POWER, power - POWER_STEP);
    }

    @Override
    public void toggleShootingMode() {
        if (shootingMode instanceof SingleShootingMode) {
            shootingMode = DOUBLE_SHOOTING_MODE;
        } else if (shootingMode instanceof DoubleShootingMode) {
            shootingMode = RAPID_SHOOTING_MODE;
        } else if (shootingMode instanceof RapidShootingMode) {
            shootingMode = SINGLE_SHOOTING_MODE;
        }
    }

    @Override
    public AbsCannon copy() {
        return new CannonA(this);
    }
}