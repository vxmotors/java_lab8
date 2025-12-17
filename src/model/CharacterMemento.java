package model;

public class CharacterMemento {
    private String name;
    private String raceType;
    private String classType;
    private Stats attributes;

    public CharacterMemento(String name, String raceType, String classType, Stats attributes) {
        this.name = name;
        this.raceType = raceType;
        this.classType = classType;
        this.attributes = new Stats(attributes);
    }

    public String getName() { return name; }
    public String getRaceType() { return raceType; }
    public String getClassType() { return classType; }
    public Stats getAttributes() { return new Stats(attributes); }
}