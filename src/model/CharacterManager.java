package model;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {
    private List<Character> characters;
    private Character currentCharacter;
    private CharacterMemento savedState;

    public CharacterManager() {
        characters = new ArrayList<>();
    }

    public void createCharacter(String name, String raceType, String classType) {
        RaceAbstractFactory raceFactory;
        if (raceType.equals("Halfling")) {
            raceFactory = new HalflingFactory();
        } else {
            raceFactory = new GoblinFactory();
        }

        ClassFactory classFactory = new ClassFactory();
        currentCharacter = new Character(name, raceFactory, classFactory, classType);
    }

    public void saveCurrentState() {
        if (currentCharacter != null) {
            savedState = new CharacterMemento(
                    currentCharacter.getName(),
                    currentCharacter.getRaceType(),
                    currentCharacter.getClassType(),
                    currentCharacter.getAttributes()
            );
        }
    }

    public void restoreState() {
        if (savedState != null) {
            currentCharacter = new Character(
                    savedState.getName(),
                    savedState.getRaceType(),
                    savedState.getClassType(),
                    savedState.getAttributes()
            );
        }
    }

    public void addCurrentToCharacters() {
        if (currentCharacter != null) {
            characters.add(currentCharacter);
        }
    }

    public List<Character> getCharacters() {
        return new ArrayList<>(characters);
    }

    public Character getCurrentCharacter() {
        return currentCharacter;
    }

    public void setCurrentCharacter(Character character) {
        this.currentCharacter = character;
    }
}