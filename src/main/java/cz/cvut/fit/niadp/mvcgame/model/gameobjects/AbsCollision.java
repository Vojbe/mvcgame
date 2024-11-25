package cz.cvut.fit.niadp.mvcgame.model.gameobjects;

import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.visitor.IVisitor;

public abstract class AbsCollision extends GameObject {
    protected AbsCollision(Position position) {
        this.position = position;
    }

    public abstract String getImageResource();

    @Override
    public void acceptVisitor(IVisitor visitor) {
        visitor.visitCollision(this);
    }
}