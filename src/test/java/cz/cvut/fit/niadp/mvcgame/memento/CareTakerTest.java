package cz.cvut.fit.niadp.mvcgame.memento;

import org.junit.Assert;
import org.junit.Test;

public class CareTakerTest {
    @Test
    public void singletonTest() {
        CareTaker careTaker1 = CareTaker.getInstance();
        CareTaker careTaker2 = CareTaker.getInstance();
        Assert.assertEquals(careTaker1.hashCode(), careTaker2.hashCode());
    }
}