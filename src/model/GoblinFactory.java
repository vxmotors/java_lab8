package model;

public class GoblinFactory implements RaceAbstractFactory {
    @Override
    public CharacterRace create() {
        return new Goblin();
    }
}
