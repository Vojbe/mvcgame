package cz.cvut.fit.niadp.mvcgame.command;

import cz.cvut.fit.niadp.mvcgame.model.IGameModel;

public abstract class AbstractGameCommand {
    final IGameModel model;
    Object memento;

    protected AbstractGameCommand(IGameModel model) {
        this.model = model;
    }

    protected abstract void execute();

    public AbstractGameCommand doExecute() {
        memento = model.createMemento();
        execute();
        return this;
    }

    public void unExecute() {
        model.setMemento(memento);
    }
}