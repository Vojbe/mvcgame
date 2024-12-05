package cz.cvut.fit.niadp.mvcgame.model.gameobjects;

import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.prototype.IPrototype;
import cz.cvut.fit.niadp.mvcgame.visitor.IVisitor;

import java.util.List;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.HIT_RANGE;

public abstract class AbsEnemy extends GameObject implements IPrototype {
    protected AbsEnemy(Position position) {
        this.position = position;
    }

    protected boolean isHit(Position position) {
        if (position.getX() <= (this.position.getX() + HIT_RANGE) && position.getX() >= (this.position.getX() - HIT_RANGE)) {
            return position.getY() <= (this.position.getY() + HIT_RANGE) && position.getY() >= (this.position.getY() - HIT_RANGE);
        }
        return false;
    }

    public abstract int isDestroyed(List<AbsMissile> missiles);

    public abstract String getImageResource();

    @Override
    public abstract AbsEnemy copy();

    @Override
    public void acceptVisitor(IVisitor visitor) {
        visitor.visitEnemy(this);
    }
}