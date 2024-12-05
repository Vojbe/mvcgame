package cz.cvut.fit.niadp.mvcgame.builder;

public class ArmyDirector {
    IArmyBuilder armyBuilder;

    public ArmyDirector(IArmyBuilder armyBuilder) {
        this.armyBuilder = armyBuilder;
    }

    public void setArmyBuilder(IArmyBuilder armyBuilder) {
        this.armyBuilder = armyBuilder;
    }

    public void makeArmy() {
        armyBuilder.reset();
        armyBuilder.addNormal();
        armyBuilder.addStrong();
    }
}