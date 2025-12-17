package model;
import java.util.Arrays;
import java.util.Random;


public class Dice {
    private static Random random = new Random();

    public static int[] roll(int diceCount) {
        int[] results = new int[diceCount];
        for (int i = 0; i < diceCount; i++) {
            results[i] = random.nextInt(6) + 1;
        }
        return results;
    }

    public static int rollStat() {
        int[] rolls = roll(4);
        Arrays.sort(rolls);
        return rolls[1] + rolls[2] + rolls[3];
    }
}
