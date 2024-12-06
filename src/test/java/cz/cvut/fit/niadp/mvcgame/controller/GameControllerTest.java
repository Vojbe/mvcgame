package cz.cvut.fit.niadp.mvcgame.controller;

import cz.cvut.fit.niadp.mvcgame.command.*;
import cz.cvut.fit.niadp.mvcgame.memento.CareTaker;
import cz.cvut.fit.niadp.mvcgame.model.IGameModel;
import org.junit.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameKeys.*;

public class GameControllerTest {
    @Test
    public void testKeyProcessing() {
        IGameModel model = Mockito.mock(IGameModel.class);
        Mockito.when(model.createMemento()).thenReturn(new Object());
        CareTaker careTaker = CareTaker.getInstance();
        careTaker.setModel(model);
        GameController controller = new GameController(model);
        List<String> keys = new ArrayList<>(
                Arrays.asList(UP_KEY, DOWN_KEY, AIM_UP_KEY, AIM_DOWN_KEY, POWER_UP_KEY, POWER_DOWN_KEY, SHOOT_KEY,
                        STORE_GAME_SNAPSHOT_KEY, RESTORE_GAME_SNAPSHOT_KEY, UNDO_LAST_COMMAND,
                        TOGGLE_MOVING_STRATEGY_KEY, TOGGLE_SHOOTING_MODE_KEY)
        );

        controller.processPressedKeys(keys);
        Mockito.verify(model, Mockito.times(1)).cannonShoot();
        Mockito.verify(model, Mockito.times(1)).undoLastCommand();
        Mockito.verify(model, Mockito.times(1)).createMemento();
        Mockito.verify(model, Mockito.times(1)).setMemento(Mockito.any(Object.class));
        Mockito.verify(model, Mockito.times(1)).registerCommand(Mockito.any(MoveCannonUpCommand.class));
        Mockito.verify(model, Mockito.times(1)).registerCommand(Mockito.any(MoveCannonDownCommand.class));
        Mockito.verify(model, Mockito.times(1)).registerCommand(Mockito.any(AimCannonUpCommand.class));
        Mockito.verify(model, Mockito.times(1)).registerCommand(Mockito.any(AimCannonDownCommand.class));
        Mockito.verify(model, Mockito.times(1)).registerCommand(Mockito.any(CannonPowerUpCommand.class));
        Mockito.verify(model, Mockito.times(1)).registerCommand(Mockito.any(CannonPowerDownCommand.class));
        Mockito.verify(model, Mockito.times(1)).registerCommand(Mockito.any(ToggleMovingStrategyCommand.class));
        Mockito.verify(model, Mockito.times(1)).registerCommand(Mockito.any(ToggleShootingModeCommand.class));
    }
}
