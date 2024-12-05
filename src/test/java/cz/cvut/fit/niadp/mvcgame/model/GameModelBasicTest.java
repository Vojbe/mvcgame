package cz.cvut.fit.niadp.mvcgame.model;

import cz.cvut.fit.niadp.mvcgame.command.MoveCannonUpCommand;
import org.junit.Assert;
import org.junit.Test;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameConfig.MOVE_STEP;

public class GameModelBasicTest {

    @Test
    public void undoLastCommandTest() {
        IGameModel gameModel = new GameModel();
        int beginCannonPosition = gameModel.getCannonPosition().getY();
        gameModel.registerCommand(new MoveCannonUpCommand(gameModel));
        gameModel.update();
        Assert.assertEquals(beginCannonPosition - MOVE_STEP, gameModel.getCannonPosition().getY());
        gameModel.undoLastCommand();
        Assert.assertEquals(beginCannonPosition, gameModel.getCannonPosition().getY());
    }
}