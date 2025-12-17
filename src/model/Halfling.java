package model;

public class Halfling extends CharacterRace {
    public Halfling() {
        super("Lightfoot Halfling");
        bonuses.addBonus("Dexterity", 2);
        bonuses.addBonus("Charisma", 1);
    }

    @Override
    public void saySMTH() {
        System.out.println("Halfling says: 'May your larder be full and your feet light!'");
    }
}
