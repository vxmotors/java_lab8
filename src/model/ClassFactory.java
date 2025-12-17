package model;

public class ClassFactory {
    public CharacterClass getClass(String classType) {
        if (classType == null) {
            return null;
        }

        if (classType.equalsIgnoreCase("PALADIN")) {
            return new Paladin();
        } else if (classType.equalsIgnoreCase("ROGUE")) {
            return new Rogue();
        }

        return null;
    }
}
