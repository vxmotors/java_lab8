package model;

public class Rogue extends CharacterClass {
    public Rogue() {
        super("Rogue", 8);
    }

    @Override
    public void printAbilities() {
        System.out.println("Rogue Ability: Sneak Attack");
    }
}

