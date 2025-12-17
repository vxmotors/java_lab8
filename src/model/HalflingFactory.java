package model;

public class HalflingFactory implements RaceAbstractFactory {
    @Override
    public CharacterRace create() {
        return new Halfling();
    }
}
