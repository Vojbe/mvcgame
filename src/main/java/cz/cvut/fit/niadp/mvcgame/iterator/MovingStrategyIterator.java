package cz.cvut.fit.niadp.mvcgame.iterator;

import cz.cvut.fit.niadp.mvcgame.strategy.IMovingStrategy;
import cz.cvut.fit.niadp.mvcgame.strategy.RandomMovingStrategy;
import cz.cvut.fit.niadp.mvcgame.strategy.RealisticMovingStrategy;
import cz.cvut.fit.niadp.mvcgame.strategy.SimpleMovingStrategy;

public class MovingStrategyIterator implements IMovingStrategyIterator {
    IMovingStrategy currentStrategy;

    public MovingStrategyIterator() {
        this.currentStrategy = new SimpleMovingStrategy();
    }

    @Override
    public IMovingStrategy getNext() {
        if (currentStrategy instanceof SimpleMovingStrategy) {
            currentStrategy = new RealisticMovingStrategy();
        } else if (currentStrategy instanceof RealisticMovingStrategy) {
            currentStrategy = new RandomMovingStrategy();
        } else if (currentStrategy instanceof RandomMovingStrategy) {
            currentStrategy = new SimpleMovingStrategy();
        }

        return currentStrategy;
    }

    @Override
    public IMovingStrategy getCurrent() {
        return currentStrategy;
    }
}