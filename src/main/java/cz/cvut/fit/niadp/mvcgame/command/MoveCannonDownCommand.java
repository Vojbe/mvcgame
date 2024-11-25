package cz.cvut.fit.niadp.mvcgame.command;

import cz.cvut.fit.niadp.mvcgame.model.IGameModel;

public class MoveCannonDownCommand extends AbstractGameCommand {
    public MoveCannonDownCommand(IGameModel model) {
        super(model);
    }

    @Override
    protected void execute() {
        model.moveCannonDown();
    }
}