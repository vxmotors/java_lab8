package model;

public abstract class CharacterRace implements DataElement {
    protected String name;
    protected Stats bonuses;

    public CharacterRace(String name) {
        this.name = name;
        this.bonuses = new Stats();
    }

    public String getName() {
        return name;
    }

    public Stats getRaceBonuses() {
        return bonuses;
    }

    public void print() {
        System.out.println("Race: " + name);
        System.out.println("Bonuses: " + bonuses);
    }

    public abstract void saySMTH();

    @Override
    public void accept(DataElementVisitor visitor) {
        visitor.visit(this);
    }
}
