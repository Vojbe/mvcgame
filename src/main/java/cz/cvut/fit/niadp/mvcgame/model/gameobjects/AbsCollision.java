package cz.cvut.fit.niadp.mvcgame.model.gameobjects;

import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.prototype.IPrototype;
import cz.cvut.fit.niadp.mvcgame.visitor.IVisitor;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.COLLISION_LIFETIME;

public abstract class AbsCollision extends LifetimeLimitedGameObject implements IPrototype {
    protected AbsCollision(Position position) {
        super(position);
    }

    public boolean readyToDestroy() {
        return COLLISION_LIFETIME <= getAge();
    }

    public abstract String getImageResource();

    @Override
    public abstract AbsCollision copy();

    @Override
    public void acceptVisitor(IVisitor visitor) {
        visitor.visitCollision(this);
    }
}