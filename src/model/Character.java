package model;

import java.util.ArrayList;
import java.util.List;

public class Character implements DataElement {
    private String name;
    private List<DataElement> elements;

    public Character(String name, RaceAbstractFactory raceFactory, ClassFactory classFactory, String classType) {
        this.name = name;
        this.elements = new ArrayList<>();

        CharacterRace race = raceFactory.create();
        CharacterClass charClass = classFactory.getClass(classType);
        Stats attributes = new Stats();
        attributes.generate();

        Stats raceBonuses = race.getRaceBonuses();
        attributes.addBonus("Strength", raceBonuses.getStat("Strength"));
        attributes.addBonus("Dexterity", raceBonuses.getStat("Dexterity"));
        attributes.addBonus("Constitution", raceBonuses.getStat("Constitution"));
        attributes.addBonus("Intelligence", raceBonuses.getStat("Intelligence"));
        attributes.addBonus("Wisdom", raceBonuses.getStat("Wisdom"));
        attributes.addBonus("Charisma", raceBonuses.getStat("Charisma"));

        if (charClass != null) {
            charClass.setConBonus(attributes.getConstitution());
        }

        elements.add(race);
        elements.add(charClass);
        elements.add(attributes);
    }

    // Конструктор для Memento
    public Character(String name, String raceType, String classType, Stats attributes) {
        this.name = name;
        this.elements = new ArrayList<>();

        CharacterRace race;
        if (raceType.equals("Halfling")) {
            race = new Halfling();
        } else {
            race = new Goblin();
        }

        CharacterClass charClass;
        if (classType.equals("Paladin")) {
            charClass = new Paladin();
        } else {
            charClass = new Rogue();
        }

        Stats finalAttributes = new Stats(attributes);

        Stats raceBonuses = race.getRaceBonuses();
        finalAttributes.addBonus("Strength", raceBonuses.getStat("Strength"));
        finalAttributes.addBonus("Dexterity", raceBonuses.getStat("Dexterity"));
        finalAttributes.addBonus("Constitution", raceBonuses.getStat("Constitution"));
        finalAttributes.addBonus("Intelligence", raceBonuses.getStat("Intelligence"));
        finalAttributes.addBonus("Wisdom", raceBonuses.getStat("Wisdom"));
        finalAttributes.addBonus("Charisma", raceBonuses.getStat("Charisma"));

        if (charClass != null) {
            charClass.setConBonus(finalAttributes.getConstitution());
        }

        elements.add(race);
        elements.add(charClass);
        elements.add(finalAttributes);
    }

    public String getName() {
        return name;
    }

    public CharacterRace getRace() {
        for (DataElement element : elements) {
            if (element instanceof CharacterRace) {
                return (CharacterRace) element;
            }
        }
        return null;
    }

    public Stats getAttributes() {
        for (DataElement element : elements) {
            if (element instanceof Stats) {
                return (Stats) element;
            }
        }
        return null;
    }

    public CharacterClass getCharacterClass() {
        for (DataElement element : elements) {
            if (element instanceof CharacterClass) {
                return (CharacterClass) element;
            }
        }
        return null;
    }

    @Override
    public void accept(DataElementVisitor visitor) {
        visitor.visit(this);
        for (DataElement element : elements) {
            element.accept(visitor);
        }
    }

    public String talk() {
        StringBuilder sb = new StringBuilder();
        sb.append("I am ").append(name).append("\n");
        CharacterRace race = getRace();
        if (race != null) {
            sb.append("Race: ").append(race.getName()).append("\n");
            sb.append("Bonuses: ").append(race.getRaceBonuses()).append("\n");
        }
        CharacterClass charClass = getCharacterClass();
        if (charClass != null) {
            sb.append("Class: ").append(charClass.toString()).append("\n");
        }
        Stats attrs = getAttributes();
        if (attrs != null) {
            sb.append("Final Attributes: ").append(attrs.toString()).append("\n");
        }
        return sb.toString();
    }

    public String getRaceType() {
        CharacterRace race = getRace();
        return race != null ? race.getName() : "";
    }

    public String getClassType() {
        CharacterClass clazz = getCharacterClass();
        return clazz != null ? clazz.toString().split(" ")[0] : "";
    }
}