package model;

public class ElementVisitor implements DataElementVisitor {
    @Override
    public void visit(Character character) {
        System.out.println("Visiting Character: " + character.getName());
        System.out.println("  - Race: " + character.getRace().getName());
        System.out.println("  - Class: " + character.getCharacterClass().getClass().getSimpleName());
    }

    @Override
    public void visit(Stats stats) {
        System.out.println("Visiting Stats: " + stats);
    }

    @Override
    public void visit(CharacterClass charClass) {
        System.out.println("Visiting CharacterClass: " + charClass);
        charClass.printAbilities();
    }

    @Override
    public void visit(CharacterRace charRace) {
        System.out.println("Visiting CharacterRace: " + charRace.getName());
        charRace.saySMTH();
    }
}

