package model;

public interface DataElementVisitor {
    void visit(Character character);
    void visit(Stats stats);
    void visit(CharacterClass charClass);
    void visit(CharacterRace charRace);
}
