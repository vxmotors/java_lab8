package model;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class JSONExporter {
    public static void exportToJson(List<Character> characters, String filename) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("[\n");
            for (int i = 0; i < characters.size(); i++) {
                Character c = characters.get(i);
                writer.write("  {\n");
                writer.write("    \"name\": \"" + c.getName() + "\",\n");
                writer.write("    \"race\": \"" + c.getRaceType() + "\",\n");
                writer.write("    \"class\": \"" + c.getClassType() + "\",\n");
                Stats attrs = c.getAttributes();
                writer.write("    \"attributes\": {\n");
                writer.write("      \"Strength\": " + attrs.getStat("Strength") + ",\n");
                writer.write("      \"Dexterity\": " + attrs.getStat("Dexterity") + ",\n");
                writer.write("      \"Constitution\": " + attrs.getStat("Constitution") + ",\n");
                writer.write("      \"Intelligence\": " + attrs.getStat("Intelligence") + ",\n");
                writer.write("      \"Wisdom\": " + attrs.getStat("Wisdom") + ",\n");
                writer.write("      \"Charisma\": " + attrs.getStat("Charisma") + "\n");
                writer.write("    }\n");
                writer.write("  }");
                if (i < characters.size() - 1) {
                    writer.write(",");
                }
                writer.write("\n");
            }
            writer.write("]\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}