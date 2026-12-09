import java.util.random.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;


public class Roll {

    static boolean reportRolls = true;
    // How many dice to roll in one command.
    int rollAmount;
    int rollModifier;
    // int size determines the die size: 100, 20, 12, 10, 8, 6, & 4.
    int rollSize;
    boolean hasAdvantage;
    boolean hasDisadvantage;

    public Roll() {
    }

    public int getRollSize(int amount, int size, int modifier, boolean advantage, boolean disadvantage) {
        rollAmount = amount;
        rollSize = size;
        rollModifier = modifier;
        hasAdvantage = advantage;
        hasDisadvantage = disadvantage;
        int result;

        boolean debug = CC5e.debug;

        // If debug is flipped to true, these statements print out to show what the method recieved.
        if (debug) {
            System.out.println("Roll formula received in getRollSize().");
            System.out.println("Roll amount = " + amount);
            System.out.println("Roll modifier = " + modifier);
            System.out.println("Has advantage = " + advantage);
            System.out.println("Has disadvantage = " + disadvantage);

        }

        Roll getRoll = new Roll();

        if (size == 100) {
            result = getRoll.d100Roll(amount, modifier, advantage, disadvantage);
            if (debug) System.out.println("Getting d100 roll...");
        } else if (size == 20) {
            result = getRoll.d20Roll(amount, modifier, advantage, disadvantage);
            if (debug) System.out.println("Getting d20 roll...");
        } else if (size == 12) {
            result = getRoll.d12Roll(amount, modifier, advantage, disadvantage);
            if (debug) System.out.println("Getting d12 roll...");
        } else if (size == 10) {
            result = getRoll.d10Roll(amount, modifier, advantage, disadvantage);
            if (debug) System.out.println("Getting d10 roll...");
        } else if (size == 8) {
            result = getRoll.d8Roll(amount, modifier, advantage, disadvantage);
            if (debug) System.out.println("Getting d8 roll...");
        } else if (size == 6) {
            result = getRoll.d6Roll(amount, modifier, advantage, disadvantage);
            if (debug) System.out.println("Getting d6 roll...");
        } else if (size == 4) {
            result = getRoll.d4Roll(amount, modifier, advantage, disadvantage);
            if (debug) System.out.println("Getting d4 roll...");
        } else {
            System.out.println("Error: invalid die size. Valid sizes: 100, 20, 12, 10, 8, 6, 4. Returning 0.");
            return 0;
        }
        return result;
    }

    // Attack Roll method.
    // **<<WIP>>**
    public int attackRoll(PlayerCharacter target, Attack attack, int modifier, boolean advantage, boolean disadvantage) {


        int result = 0;

        return result;
    }

    public int attackRoll(NPC target, Attack attack, int modifier, boolean advantage, boolean disadvantage) {

        int result = 0;
        return result;
    }

    // **<<WIP>>**
    public int damageRoll(PlayerCharacter target, int amount, int size, int modifier, boolean advantage, boolean disadvantage) {
        rollAmount = amount;
        rollSize = size;
        rollModifier = modifier;
        hasAdvantage = advantage;
        hasDisadvantage = disadvantage;
        boolean debug = CC5e.debug;

        int result = 0;
        return result;
    }

    // **<<WIP>>**
    public int damageRoll(NPC target, int amount, int size, int modifier, boolean advantage, boolean disadvantage) {

        int result = 0;
        return result;
    }

    public int d100Roll(int amount, int modifier, boolean advantage, boolean disadvantage) {
        rollModifier = modifier;
        hasAdvantage = advantage;
        hasDisadvantage = disadvantage;
        int result = 0;
        int max = 100, min = 1;
        ArrayList<Integer> d100Rolls = new ArrayList<>();

        Random dieRoll = new Random();

        if (advantage) {
            for (int a = 1; a <= amount; a++) {
                result += atAdvantage(100);
            }
            result += modifier;
        } else if (disadvantage) {
            for (int d = 1; d <= amount; d++) {
                result += atDisadvantage(100);

            }
            result += modifier;
        } else {
            for (int r = 1; r <= amount; r++) {
                result += (dieRoll.nextInt(max - min + 1) + min);

            }
            result += modifier;
        }
        return result;
    }

    public int d20Roll(int amount, int modifier, boolean advantage, boolean disadvantage) {
        rollAmount = amount;
        rollModifier = modifier;
        hasAdvantage = advantage;
        hasDisadvantage = disadvantage;
        int result = 0;
        boolean debug = CC5e.debug;

        Utilities rollDebug = new Utilities();

        Random dieRoll = new Random();

        int max = 20, min = 1;

        // Checks if adv and disadv are both true, returns average and an error if true (can't have both adv and disadv)
        if (advantage && disadvantage) {
            System.out.println("Error! Roll has both advantage and disadvantage! Returning average.");
            result = 10 + modifier;
            return result;
        }
        // If-Then-Else statement for advantage, disadvantage, and neither respectively.
        if (advantage) {
            for (int a = 1; a <= amount; a++) {
                result += atAdvantage(20);
            }
            result += modifier;
        } else if (disadvantage) {
            for (int d = 1; d <= amount; d++) {
                result += atDisadvantage(20);

            }
            result += modifier;
        } else {
            for (int r = 1; r <= amount; r++) {
                result += (dieRoll.nextInt(max - min + 1) + min);

            }
            result += modifier;
        }
        return result;
    }


    public int d12Roll(int amount, int modifier, boolean advantage, boolean disadvantage) {
        rollAmount = amount;
        rollModifier = modifier;
        hasAdvantage = advantage;
        hasDisadvantage = disadvantage;
        int result = 0;
        int max = 12, min = 1;

        Random dieRoll = new Random();

       // Advantage/Disadvantage checker.

        if (advantage) {
            for (int a = 1; a <= amount; a++) {
                result += atAdvantage(100);
            }
            result += modifier;
        } else if (disadvantage) {
            for (int d = 1; d <= amount; d++) {
                result += atDisadvantage(100);

            }
            result += modifier;
        } else {
            for (int r = 1; r <= amount; r++) {
                result += (dieRoll.nextInt(max - min + 1) + min);

            }
            result += modifier;
        }
        return result;
    }

    public int d10Roll(int amount, int modifier, boolean advantage, boolean disadvantage) {
        rollAmount = amount;
        rollModifier = modifier;
        hasAdvantage = advantage;
        hasDisadvantage = disadvantage;

        int result = 0;
        int max = 10, min = 1;

        Random dieRoll = new Random();

        if (advantage) {
            for (int a = 1; a <= amount; a++) {
                result += atAdvantage(20);
            }
            result += modifier;
        } else if (disadvantage) {
            for (int d = 1; d <= amount; d++) {
                result += atDisadvantage(20);

            }
            result += modifier;
        } else {
            for (int r = 1; r <= amount; r++) {
                result += (dieRoll.nextInt(max - min + 1) + min);

            }
            result += modifier;
        }
        return result;

    }

    public int d8Roll(int amount, int modifier, boolean advantage, boolean disadvantage) {
        rollAmount = amount;
        rollModifier = modifier;
        hasAdvantage = advantage;
        hasDisadvantage = disadvantage;
        int result = 0;
        int max = 8, min = 1;

        Random dieRoll = new Random();

        if (advantage) {
            for (int a = 1; a <= amount; a++) {
                result += atAdvantage(20);
            }
            result += modifier;
        } else if (disadvantage) {
            for (int d = 1; d <= amount; d++) {
                result += atDisadvantage(20);

            }
            result += modifier;
        } else {
            for (int r = 1; r <= amount; r++) {
                result += (dieRoll.nextInt(max - min + 1) + min);

            }
            result += modifier;
        }
        return result;

    }

    public int d6Roll(int amount, int modifier, boolean advantage, boolean disadvantage) {
        rollAmount = amount;
        rollModifier = modifier;
        hasAdvantage = advantage;
        hasDisadvantage = disadvantage;

        Random dieRoll = new Random();

        int result = 0;
        int max = 6, min = 1;

        if (advantage) {
            for (int a = 1; a <= amount; a++) {
                result += atAdvantage(20);
            }
            result += modifier;
        } else if (disadvantage) {
            for (int d = 1; d <= amount; d++) {
                result += atDisadvantage(20);

            }
            result += modifier;
        } else {
            for (int r = 1; r <= amount; r++) {
                result += (dieRoll.nextInt(max - min + 1) + min);

            }
            result += modifier;
        }
        return result;
    }

    public int d4Roll(int amount, int modifier, boolean advantage, boolean disadvantage) {
        rollAmount = amount;
        rollModifier = modifier;
        hasAdvantage = advantage;
        hasDisadvantage = disadvantage;

        int result = 0;
        int max = 4, min = 1;

        Random dieRoll = new Random();

        if (advantage) {
            for (int a = 1; a <= amount; a++) {
                result += atAdvantage(20);
            }
            result += modifier;
        } else if (disadvantage) {
            for (int d = 1; d <= amount; d++) {
                result += atDisadvantage(20);

            }
            result += modifier;
        } else {
            for (int r = 1; r <= amount; r++) {
                result += (dieRoll.nextInt(max - min + 1) + min);

            }
            result += modifier;
        }
        return result;
    }

    // Method to call when roll is at advantage. Size = die size, as outlined at the top of the class.
    private int atAdvantage(int size) {
        boolean debug = CC5e.debug;

        Utilities atAdvantagedebug = new Utilities();
        // rollSize = size;
        Random dieRoll = new Random();

        int max = size;
        int min = 1;
        int roll1 = 0;
        int roll2 = 0;

        roll1 = (dieRoll.nextInt(max - min + 1) + min);
        if (debug) System.out.println("roll1: [" + roll1 + "]");
        roll2 = (dieRoll.nextInt(max - min + 1) + min);
        if (debug) System.out.println("roll2: [" + roll2 + "]");
        if (roll1 >= roll2) {
            if (debug) {
                System.out.println("Roll picked: [" + roll1 + "]");
            }
            return roll1;
        } else {
            if (debug) {
                System.out.println("Roll picked: [" + roll2 + "]");
            }
            return roll2;
        }
    }

    // Method to call when roll is at disadvantage. Size = die size, as outlined at the top of the class.
    private int atDisadvantage(int size) {
        Random dieRoll = new Random();
        boolean debug = CC5e.debug;

        // rollSize = size;
        int max = size;
        int min = 1;
        int roll1 = 0;
        int roll2 = 0;

        roll1 = (dieRoll.nextInt(max - min + 1) + min);
        if (debug) System.out.println("roll1: [" + roll1 + "]");
        roll2 = (dieRoll.nextInt(max - min + 1) + min);
        if (debug) System.out.println("roll2: [" + roll2 + "]");
        if (roll1 <= roll2) {
            if (debug) {
                System.out.println("Roll picked: [" + roll1 + "]");
            }
            return roll1;
        } else {
            if (debug) {
                System.out.println("Roll picked: [" + roll2 + "]");
            }
            return roll2;
        }
    }

    // public void rollCommand(String rollCommand):
    // --------------------------------------------
    // Hooks up to attached roll methods in this class. Generates an integer roll result based in an input String.
    // Input string format: /roll [amount]d[size] [+/-] [modifier] [adv/disadv]
    // Example:             /roll 2d20 + 3 adv
    // Example 2:           /roll 8d10 + 8
    // [amount], [+/-], [modifier], and [adv/disadv] are optional arguments, filling in defaults:
    //   (1)   ,  (+),     (0)  ,         (neither)
    // -------------------------------------------
    // Syntax explanation:
    //
    // [amount] = how many dice to roll. Rolls each one, then adds to the total.
    // [size] = dice size. Accepted sizes are 4, 6, 8, 10, 12, 20, and 100.
    // [+/-] = whether to add (+) or subtract (-) the modifier.
    // [modifier] = number to add to/subtract from the result at the end of the entire formula. Modifier is added
    // after all dice have been rolled and advantage/disadvantage are resolved.
    // [adv/disadv] Advantage and Disadvantage respectfully. Rolls 2 of the dice, keeping only the highest if
    // adv (Advantage), or only the lowest (disadvantage). Options are mutually exclusive; you cannot have both
    // Advantage and Disadvantage on a roll.
    // For adv/disadv, both dice are part of the same die roll: two dice are rolled, one is tossed to make
    // one total dice.
    // For example, "/roll 2d20 + 3 adv" rolls the **first** d20 twice, scrapping the lower of the two rolls, then
    // rolls the **second** d20 twice, doing the same. Finally, 3 is added at the end, and the result is returned.
    // ------------------------------------------
    // Includes debug mode; checks Main for boolean debug; if true, prints out debug statements walking through
    // the entire roll process for each input.

    //TODO Print each individual die roll like this:[20], [10], [6]
    public int rollCommand(String rollCommand) {
        Utilities roll = new Utilities();
        String rollString = rollCommand;
        boolean rollCommandCompleted = false;

        // tTest = character to look for.
        char sRoll = ' ';

        // Debug print statements: Identifies and formats each roll for ease of reading.
        if (CC5e.debug) {
            System.out.println("--------------------");
            System.out.println("Test rolling String: " + rollString);
            System.out.println("Spaces found in testString: " + roll.searchString(sRoll, rollString));
            System.out.println("Character 'd' index: " + rollString.indexOf("d"));
        }

        // Checks for a roll formula being present.
        // Check for if it has "d";
        int checkd = rollString.indexOf("d");
        if (checkd == -1) {
            System.out.println("No roll formula detected: missing 'd'. Returning 0.");
            System.out.println("Roll formulas look like: /roll 3d20 + 2 adv");
            rollCommandCompleted = false;
            return 0;
            // Check if there's a number after d
        } else if (!rollString.matches(".*d+\\d+.*")) {
            System.out.println("No roll formula detected: missing number after 'd'. Returning 0.");
            System.out.println("Roll formulas look like: /roll 3d20 + 2 adv");
            rollCommandCompleted = false;
            return 0;
        } else if (!rollString.matches("/roll .*")) {
            System.out.println("No roll formula detected: missing '/roll', or a space after '/roll'. Returning 0.");
            System.out.println("Roll formulas look like: /roll 3d20 + 2 adv");
            rollCommandCompleted = false;
            return 0;
        }

        ArrayList<Integer> spaceList = new ArrayList<Integer>();

        // Searching for spaces (specified in char tTest
        spaceList = roll.searchString(sRoll, rollString);

        // Debug print statements: prints out the array containing all indexes of spaces.
        if (CC5e.debug) {
            System.out.println("Printing testList: " + spaceList);
        }


        // Declare spaces indexes as separate ints.
        int intFirst = -1;
        int intSecond = -1;
        boolean isIntSecond = false;
        int intThird = -1;
        boolean isIntThird = false;
        int intFourth = -1;
        boolean isIntFourth = false;
        int intd = -1;
        boolean isIntd = true;

        // Initialize above variables if there's enough spaces (AKA if rollList is long enough);
        intFirst = spaceList.get(0);
        if (spaceList.size() >= 2) {
            intSecond = spaceList.get(1);
            isIntSecond = true;
        }
        if (spaceList.size() >= 3) {
            intThird = spaceList.get(2);
            isIntThird = true;
        }
        if (spaceList.size() >= 4) {
            intFourth = spaceList.get(3);
            isIntFourth = true;
        }
        intd = rollString.indexOf("d");

        // index where a 'd' was found.
        int indexAmount = intd;

        // Get amount
        int amount;
        String amountString = rollString.substring(intFirst + 1, intd);
        if (amountString.equals("")) {
            amount = 1;
        } else {
            amount = Integer.parseInt(amountString);
        }
        // Debug print statement: Prints finished amount variable
        if (CC5e.debug) System.out.println("Amount: " + amount);

        // Get size
        String sizeString;
        int stringOnlyd;
        if (isIntSecond) {
            sizeString = rollString.substring(intd + 1, intSecond);
        } else {
            stringOnlyd = rollString.length();
            sizeString = rollString.substring(intd + 1, stringOnlyd);
        }
        int size = Integer.parseInt(sizeString);

        // Debug print statement: Prints finished size variable.
        if (CC5e.debug) System.out.println("Size: d" + size);

        // Get modifier

        int modifier = 0;
        boolean isNegative = false;

        String funcPos = "";
        String modString = "";
        int opPos = 0;
        if (intThird != -1) {
            int modPos = 0;
            // Check to see if it's a plus or a minus, then sets String funcPos t
            int plusPos = rollString.indexOf("+");
            int minusPos = rollString.indexOf("-");
            if (plusPos != -1) {
                opPos = plusPos;
                funcPos = rollString.substring(plusPos + 1);
            } else if (minusPos != -1) {
                opPos = minusPos;
                funcPos = rollString.substring(minusPos + 1);
            } else {
                System.out.println("Unknown operator! Please only ise '+' and '-'!");
                System.out.println("Modifier has been set to 0.");
                modifier = 0;
            }
            if (CC5e.debug) {
                System.out.println("Operator function position: " + funcPos);
            }

            // Check for and remove leading space
            if (funcPos.indexOf(" ") == 0) {
                funcPos = funcPos.substring(1);
                if (CC5e.debug) {
                    System.out.println("funcPos after removing leading space: " + funcPos);
                }
            }


            // Check to see if there's any numbers beyond modPos
            if (funcPos.matches("\\d(?!\\d).*")) {
                modPos = opPos;
                modString = funcPos.substring(0, 1);
                if (CC5e.debug) {
                    System.out.println("Modifier length: 1");
                }
            } else if (funcPos.matches("\\d\\d(?!\\d).*")) {
                modPos = opPos;
                modString = funcPos.substring(0, 2);
                if (CC5e.debug) {
                    System.out.println("Modifier length: 2");
                }
            } else if (funcPos.matches("\\d\\d\\d(?!\\d).*")) {
                modPos = opPos;
                modString = funcPos.substring(0, 3);
            } else if (funcPos.matches("\\d\\d\\d\\d.*")) {
                System.out.println("Error in modifier isolation: modifier cannot be greater than 3 digits.");
            } else {
                System.out.println("Error in modifier isolation; at Roll, at rollCommand(), in modifier.");
                System.out.println("Modifier has been set to 0.");
                modifier = 0;
            }

            if (CC5e.debug) {
                System.out.println("modString: " + modString);
            }
            modifier = Integer.parseInt(modString);

            // Gets whether modifier is positive or negative.

            int isPlus = rollString.indexOf("+");
            int isMinus = rollString.indexOf("-");
            if (isPlus > -1) {
                if (isMinus == -1) {
                    isNegative = false;
                    // Debug print statement: Prints if this code block finds the modifier to be positive (+).
                    if (CC5e.debug) System.out.println("Add modifier.");
                }
            } else if (isMinus > -1) {
                if (isPlus == -1) {
                    isNegative = true;
                    // Debug print statement: Prints if this code block finds the modifier to be negative (-).
                    if (CC5e.debug) {
                        System.out.println("Subtract modifier.");
                    }
                }
            } else if (isPlus == -1 && isMinus == -1) {
                System.out.println("No modifier present. Default: Add");
                isNegative = false;
            } else {
                System.out.println("Error: Unknown modifier operator. Default: Add");
                isNegative = false;
            }

            // Since modifier is added in roll method, flips modifier value to negative.
            if (isNegative) {
                modifier = modifier * -1;
            }
            // Debug print statement: Prints the finished modifier value.
            if (CC5e.debug) System.out.println("modValue: " + modifier);
        }
        // If no modifier is found, and it's in debug mode, prints this statement.
        if (modifier == 0)
            if (CC5e.debug) {
                System.out.println("No modifier found. Default: 0.");
            }


        // Get adv/disadv
        boolean advantage = false;
        boolean disadvantage = false;

        // Find if either is present

        int eitherInd = rollString.indexOf("adv");

        // Check for if indexOf("adv") found either. If so, rest of block runs.
        if (eitherInd != -1) {
            if (CC5e.debug ) System.out.println("Found either advantage or disadvantage! Checking...");
            String advDisadv = rollString.substring(eitherInd - 4);

            if (eitherInd != -1) {
                // Check for adv only
                if (advDisadv.matches(".*[^sSiI].[^sS].[aA][dD][vV]")) {
                    advantage = true;
                    if (CC5e.debug) System.out.println("Advantage found.");
                }
                // Check for disadvantage
                if (advDisadv.matches(".*[dD][iI][sS][aA][dD][vV]")) {
                    disadvantage = true;
                    if (CC5e.debug) System.out.println("Disadvantage found.");

                }
                // NAND: If both advantage and disadvantage found, flips both to false.
                if (advantage && disadvantage) {
                    advantage = false;
                    disadvantage = false;
                    if (CC5e.debug) System.out.println("Advantage and Disadvantage cancel out.");
                } else {
                    if (CC5e.debug)
                        System.out.println("Advantage: " + advantage + ", Disadvantage: " + disadvantage + ".");
                }
            }
        }

            /*
            if ((rollString.length()) > 12) {
                int advIndex = rollString.indexOf("adv");
                int disadvIndex = rollString.indexOf("disadv");
                if (disadvIndex != -1) {
                    disadvantage = true;
                    // Debug print statement: If 'adv' is found in the roll formula, prints "At advantage."
                    if (CC5e.debug) System.out.println("At disadvantage.");
                } else if (advIndex != -1) {
                    advantage = true;
                    // Debug print statement: If 'disadv' is found in the roll formula, prints "At disadvantage."
                    if (CC5e.debug) System.out.println("At advantage.");
                } else {
                    // Debug print statement: If no 'adv' or 'disadv' are found in the roll formula, prints as such.
                    if (CC5e.debug) System.out.println("No advantage or disadvantage.");
                }
            }

             */

            // Finished roll statement, plugs into getRollSize to complete the roll.
            rollCommandCompleted = true;
            return getRollSize(amount, size, modifier, advantage, disadvantage);

        }


    }







