package model;

public abstract class CharacterClass implements DataElement {
    protected String name;
    protected int baseHP;
    protected int conBonus;

    public CharacterClass(String name, int baseHP) {
        this.name = name;
        this.baseHP = baseHP;
    }

    public void setConBonus(int constitution) {
        this.conBonus = (int)Math.floor(constitution / 2.0) - 5;
    }

    public int getHP() {
        return baseHP + conBonus;
    }

    public abstract void printAbilities();

    @Override
    public void accept(DataElementVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return name + " (HP: " + getHP() + ")";
    }
}

