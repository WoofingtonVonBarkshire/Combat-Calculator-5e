package Main;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Utilities {


    // A method for returning an array of all indexes of a specific char within a string.
    public static ArrayList<Integer> searchString(char lookFor, String lookThru) {
        ArrayList<Integer> list = new ArrayList<>();
        list.clear();
        int lt = lookThru.length();
        int c;
        for (c = 0; c < lt; c++) {
            char found = lookThru.charAt(c);
            if (found == lookFor) {
                list.add(c);
            }
        }
        return list;
    }

    // Returns the ability score from the Array.
    public static int getAbilityScore(int[] abilityScores, String input) {
        int index;

        if (CC5e.debug) System.out.println("getAbilityScore received Array input: " + Arrays.toString(abilityScores));
        if (CC5e.debug) System.out.println("getAbilityScore received String input: \"" + input + "\"");

        if (input.matches("(?i)(STR)")) {
            index = 0;
        } else if (input.matches("(?i)(DEX)")) {
            index = 1;
        } else if (input.matches("(?i)(CON)")) {
            index = 2;
        } else if (input.matches("(?i)(INT)")) {
            index = 3;
        } else if (input.matches("(?i)(WIS)")) {
            index = 4;
        } else if (input.matches("(?i)(CHA)")) {
            index = 5;
        } else {
            System.out.println("Error: Ability Score not recognized!");
            System.out.println("Accepted inputs (case insensitive, no quotes): \"STR\", \"DEX\", \"CON\", \"INT\", \"WIS\", \"CHA\"");
            System.out.println("Make sure you dont have any spaces or extra characters.");
            return 0;
        }

        if (CC5e.debug) System.out.println("getAbilityScores returning: " + abilityScores[index]);
        int result = abilityScores[index];
        return result;
    }

    // Uses getAbilityScore() to calculate the modifier.
    public static int getAbilityModifier(int[] abilityScores, String input) {
        int result = getAbilityScore(abilityScores, input);
        if (CC5e.debug) System.out.println("getAbilityModifier() recieved: " + result);
        if (CC5e.debug) System.out.println("getAbilityModifier() returning: " + ((result - 10) / 2));
        return (result - 10) / 2;
    }

    public static int getInitiative(Creature inCreature) {
        inCreature.initiative = getAbilityModifier(inCreature.abilityScores, "DEX");
        return inCreature.initiative;
    }

    // Returns the correct skill from the Array fed in.
    public static int getSkills(int[] skills) {
        return 0;
    }

    public static boolean checkStringForNums(String input) {
        int length = input.length();

        for (int i = 0; i < length; i++) {
            char ch = input.charAt(i);
            String value = String.valueOf(ch);
            if (value.matches("\\d")) return true;
        }
        return false;

    }

    public static int getIntFromString(String input) {
        // TODO: Check for blank Strings, check for Strings that don't have ints, strip everything except Ints, check for blank
        //TODO: AGAIN, then parseInt and return it. Otherwise, return 0.
        int result = 0;
        // Check for blanks first.
        if (input.isEmpty()) {
            if (CC5e.debug) System.out.println("getIntFromString received empty input. Returning 0.");
            return 0;
        } else if (!checkStringForNums(input)) {
            if (CC5e.debug) System.out.println("getIntFromString received an input with no integers. Returning 0.");
            return 0;
        } else {
            if (CC5e.debug) System.out.println("getIntFromString: input accepted.");
        }
        String joined = "";
        int length = input.length();
        for (int i = 0; i < length; i++) {
            char ch = input.charAt(i);
            String value = String.valueOf(ch);
            if (value.matches("[!\\d]")) {
                joined = joined.concat(value);
            }
        }
        try {
            result = Integer.parseInt(joined);
        } catch (NumberFormatException e) {
            System.out.println("Error: result of Utilities.getIntFromString is not an integer!");
            e.printStackTrace();
        }
        return result;

    }

}


