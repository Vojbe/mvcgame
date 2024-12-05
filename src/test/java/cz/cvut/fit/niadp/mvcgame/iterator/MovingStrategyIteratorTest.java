package cz.cvut.fit.niadp.mvcgame.iterator;

import cz.cvut.fit.niadp.mvcgame.strategy.*;
import org.junit.Assert;
import org.junit.Test;

public class MovingStrategyIteratorTest {
    @Test
    public void testIterator() {
        IMovingStrategyIterator iterator = new MovingStrategyIterator();
        Assert.assertTrue(iterator.getCurrent() instanceof SimpleMovingStrategy);
        iterator.getNext();
        Assert.assertTrue(iterator.getCurrent() instanceof RealisticMovingStrategy);
        iterator.getNext();
        Assert.assertTrue(iterator.getCurrent() instanceof RandomMovingStrategy);
        iterator.getNext();
        Assert.assertTrue(iterator.getCurrent() instanceof OscillatingMovingStrategy);
        iterator.getNext();
        Assert.assertTrue(iterator.getCurrent() instanceof SimpleMovingStrategy);
    }
}
