package model;

public class Goblin extends CharacterRace {
    public Goblin() {
        super("Goblin");
        bonuses.addBonus("Dexterity", 2);
        bonuses.addBonus("Constitution", 1);
    }

    @Override
    public void saySMTH() {
        System.out.println("Goblin says: 'Shiny things for me!'");
    }
}

