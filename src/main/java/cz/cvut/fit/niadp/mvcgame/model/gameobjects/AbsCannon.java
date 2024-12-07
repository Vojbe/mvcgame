package cz.cvut.fit.niadp.mvcgame.model.gameobjects;

import cz.cvut.fit.niadp.mvcgame.prototype.IPrototype;
import cz.cvut.fit.niadp.mvcgame.state.DoubleShootingMode;
import cz.cvut.fit.niadp.mvcgame.state.IShootingMode;
import cz.cvut.fit.niadp.mvcgame.state.RapidShootingMode;
import cz.cvut.fit.niadp.mvcgame.state.SingleShootingMode;
import cz.cvut.fit.niadp.mvcgame.visitor.IVisitor;

import java.util.List;

public abstract class AbsCannon extends GameObject implements IPrototype {
    protected double angle;
    protected int power;
    protected int missilesFired;
    protected int moveCount;
    protected IShootingMode shootingMode;
    protected static final IShootingMode SINGLE_SHOOTING_MODE = new SingleShootingMode();
    protected static final IShootingMode DOUBLE_SHOOTING_MODE = new DoubleShootingMode();
    protected static final IShootingMode RAPID_SHOOTING_MODE = new RapidShootingMode();

    public abstract void moveUp();

    public abstract void moveDown();

    public abstract List<AbsMissile> shoot();

    public abstract void primitiveShoot();

    public abstract void aimUp();

    public abstract void aimDown();

    public abstract void powerUp();

    public abstract void powerDown();

    public abstract void toggleShootingMode();

    public IShootingMode getShootingMode() {
        return shootingMode;
    }

    public double getAngle() {
        return angle;
    }

    public int getPower() {
        return power;
    }

    public int getMissilesFired() {
        return missilesFired;
    }

    public int getMoveCount() {
        return moveCount;
    }

    @Override
    public abstract AbsCannon copy();

    @Override
    public void acceptVisitor(IVisitor visitor) {
        visitor.visitCannon(this);
    }
}