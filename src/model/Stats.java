package model;

import java.util.HashMap;

public class Stats implements DataElement {
    private HashMap<String, Integer> stats;

    public Stats() {
        stats = new HashMap<>();
        stats.put("Strength", 0);
        stats.put("Dexterity", 0);
        stats.put("Constitution", 0);
        stats.put("Intelligence", 0);
        stats.put("Wisdom", 0);
        stats.put("Charisma", 0);
    }

    // Конструктор копіювання
    public Stats(Stats other) {
        this.stats = new HashMap<>(other.stats);
    }

    public void generate() {
        stats.put("Strength", Dice.rollStat());
        stats.put("Dexterity", Dice.rollStat());
        stats.put("Constitution", Dice.rollStat());
        stats.put("Intelligence", Dice.rollStat());
        stats.put("Wisdom", Dice.rollStat());
        stats.put("Charisma", Dice.rollStat());
    }

    public void addBonus(String stat, int bonus) {
        if (stats.containsKey(stat)) {
            stats.put(stat, stats.get(stat) + bonus);
        }
    }

    public Integer getStat(String stat) {
        return stats.get(stat);
    }

    public int getConstitution() {
        return getStat("Constitution");
    }

    @Override
    public void accept(DataElementVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Stats{" +
                "Strength=" + stats.get("Strength") +
                ", Dexterity=" + stats.get("Dexterity") +
                ", Constitution=" + stats.get("Constitution") +
                ", Intelligence=" + stats.get("Intelligence") +
                ", Wisdom=" + stats.get("Wisdom") +
                ", Charisma=" + stats.get("Charisma") +
                '}';
    }
}