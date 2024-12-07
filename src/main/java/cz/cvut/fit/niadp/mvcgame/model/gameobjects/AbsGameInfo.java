package cz.cvut.fit.niadp.mvcgame.model.gameobjects;

import cz.cvut.fit.niadp.mvcgame.model.IGameModel;
import cz.cvut.fit.niadp.mvcgame.model.Position;
import cz.cvut.fit.niadp.mvcgame.visitor.IVisitor;

import static cz.cvut.fit.niadp.mvcgame.config.MvcGameKeys.*;

public abstract class AbsGameInfo extends GameObject {
    private IGameModel model;

    protected AbsGameInfo(IGameModel model) {
        this.model = model;
        this.position = new Position(10, 10);
    }

    public void setModel(IGameModel model) {
        this.model = model;
    }

    public String getInfo() {
        return "NI-ADP Game Info and Controls\n" +
                "===================================\n" +
                "Move Up - " + UP_KEY + " | " + "Move Down - " + DOWN_KEY + " | " + "Shoot - " + SHOOT_KEY + "\n" +
                "Undo - " + UNDO_LAST_COMMAND + " | " + "Save - " + STORE_GAME_SNAPSHOT_KEY + " | " + "Load - " + RESTORE_GAME_SNAPSHOT_KEY + " | " + "Exit - " + EXIT_KEY + "\n" +
                "Angle: " + Math.round(Math.toDegrees(model.getCannon().getAngle()) * -100.0) / 100.0 + "% (+" + AIM_UP_KEY + " / -" + AIM_DOWN_KEY + ")\n" +
                "Power: " + model.getCannon().getPower() + " (+" + POWER_UP_KEY + " / -" + POWER_DOWN_KEY + ")\n" +
                "Shooting mode: " + model.getShootingMode().getName() + " (" + TOGGLE_SHOOTING_MODE_KEY + ")\n" +
                "Moving mode: " + model.getMovingStrategy().getName() + " (" + TOGGLE_MOVING_STRATEGY_KEY + ")\n" +
                "Score: " + model.getScore() + " | " + "Missiles Fired: " + model.getCannon().getMissilesFired() + " | " + "Moves Made: " + model.getCannon().getMoveCount() + "\n";
    }

    @Override
    public void acceptVisitor(IVisitor visitor) {
        visitor.visitGameInfo(this);
    }
}