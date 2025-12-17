package model;

public class Paladin extends CharacterClass {
    public Paladin() {
        super("Paladin", 10);
    }

    @Override
    public void printAbilities() {
        System.out.println("Paladin Abilities: Bless, Aura of Life");
    }
}

