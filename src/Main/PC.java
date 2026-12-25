package Main;

import java.io.*;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

// TODO: Methods for getting attribute modifiers and attribute totals, dexMod and dex respectively.
// TODO: Method for updating PC in a HashMap.
// - Should only be called if something major changes, like stats, name, catchphrase, etc. Maybe even prompt the user if
//   and ask if they want to save.

public class PC extends Creature implements Serializable {
    @Serial
    private static final long serialVersionUID = 153L;
    // Player's Name
    public String PCPlayer = "DM";

    // Death saves
    public boolean isDying = false;
    public int deathSaveFailures = 0;
    public int deathSaveSuccesses = 0;


    public ArrayList<String> conditions = new ArrayList<>();

    public HashMap<String, PC> PCList = new HashMap<>();

    // }<>----{CONSTRUCTOR}----<>{
    // For non-multiclassed PCs
    public PC(String name, String PCPlayer, String catchphrase, String playClass, int level,
              int maxHP, int AC) {

        super(name, playClass, level, maxHP, AC);
        this.PCPlayer = PCPlayer;
        this.catchphrase = catchphrase;
        System.out.println(name + "'s ability scores: " + Arrays.toString(this.abilityScores));

    }

    // }<>----{CONSTRUCTOR}----<>{
    // For multiclassed PCs:
    public PC(String name, String PCPlayer, String catchphrase, String playClass, int level, String playClass2, int level2,
              int maxHP, int AC) {

        // In case I forget, this connects to Creature. super must be the first line in the Constructor body.
        super(name, playClass, level, playClass2, level2, maxHP, AC);
        this.PCPlayer = PCPlayer;
        this.catchphrase = playClass;


        // Quickly assign HP to max HP, until it's changed.
        HP = maxHP;

        // Add PC to PC list:

    }

    public String toString() {
        if (this.playClass2.equals("None")) {
            return "<PC: " + name + "> Player: " + PCPlayer + ". " + playClass + ", " + level +
                    ". HP: " + HP + "/" + maxHP + ".";
        } else {
            return "<PC: " + name + "> Player: " + PCPlayer + ". " + playClass + ", " + level +
                    "; " + playClass2 + ", " + level2 + "." + HP + "/" + maxHP + ".";
        }
    }

    public String getPCInfo() {
        if (this.playClass2.equals("None")) {
            return "<<Player Character: " + name + ">>\n Played by: " + PCPlayer + "! \n Catchphrase: " + catchphrase +
                    "\n Class: " + playClass + " " + level + "\n HP: " + HP + "/" + maxHP + ".\n AC: " + AC +
                    ", Initiative mod: " + initiative + ".\n Ability scores: STR " + abilityScores[0] + ", DEX "
                    + abilityScores[1] + ", CON " + abilityScores[2] + ", WIS " + abilityScores[3] + ", INT "
                    + abilityScores[4] + ", CHA " + abilityScores[5] + ".";
        } else {
            return "<<Player Character: " + name + ">>\n Played by: " + PCPlayer + "! \n Catchphrase: " + catchphrase +
                    "\n Class: " + playClass + " " + level + "; " + playClass2 + ", " + level2 + "\n HP: " + HP + "/" + maxHP + ".\n AC: " + AC +
                    ", Initiative mod: " + initiative + ".\n Ability scores: STR " + abilityScores[0] + ", DEX "
                    + abilityScores[1] + ", CON " + abilityScores[2] + ", WIS " + abilityScores[3] + ", INT "
                    + abilityScores[4] + ", CHA " + abilityScores[5] + ".";

        }
    }

    // Add attacks
    public void addAttack(Attack attackToAdd) {
        this.attacks.put(attackToAdd.attackName, attackToAdd);
    }

    // Death Saves
    public void deathSaves(PC dyingPC) {
        Roll deathSaves = new Roll();

        if (isDying) {
            HP = 0;
            if (deathSaveSuccesses > 3 && deathSaveFailures > 3) {
                int result = deathSaves.rollDeathSave(this);
                if (result >= 10 && result != 20) {
                    deathSaveSuccesses++;
                }
                // TODO: Hook up to crits better. 20 can (and shouldn't) happen from modifiers. Perhaps feed in the mod and subtr. for nat rolls.
                if (result == 20) {
                    this.isDying = false;
                    this.HP = 1;
                    deathSaveSuccesses = 0;
                    deathSaveFailures = 0;
                    System.out.println("Nat 20 death save! " + name + " pops back up at 1hp.");
                }
                if (result >= 9) {
                    deathSaveFailures++;
                }
                if (result == 1) {
                    deathSaveFailures += 2;
                }
                if (deathSaveFailures >= 3) {
                    PCDeath(this, "Failed 3 death saves.");
                }
                if (deathSaveSuccesses >= 3) {
                    isDying = false;
                    deathSaveSuccesses = 0;
                    deathSaveFailures = 0;
                    System.out.println("PC " + name + " succeeded their death saves!");
                }
            }

        } else {
            System.out.println("PC " + name + "is not dying. No death saves required.");
        }
    }

    public void PCDeath(PC deadPC, String reason) {

        System.out.println("PC " + deadPC + " has died. Cause: " + reason);
        isAlive = false;
    }

    public boolean savePC(PC PCtoSave) {

        // take in PC
        // Get PCList from file
        PCList = getPCList();
        // Add new PC
        PCList.put(PCtoSave.name, PCtoSave);
        // Save/overwrite PCList to file
        savePCList(PCList);
        return true;
        // File path: "src\\data\\Object Lists\\PCs.dat"
    }


    // Gets PCList from file.
    public static HashMap<String, PC> getPCList() {
        HashMap<String, PC> grabbedPCList = new HashMap<>();

        try (ObjectInputStream inPC = new ObjectInputStream(
                new FileInputStream("src\\data\\Object Lists\\PCs.dat"))) {
            grabbedPCList = (HashMap<String, PC>) inPC.readObject();
            if (CC5e.debug) System.out.println("Found PCList");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading PCList from PCs.dat");
            e.printStackTrace();
        }
        return grabbedPCList;
    }

    public void savePCList(HashMap<String, PC> savePCList) {

        try (ObjectOutputStream save = new ObjectOutputStream(
                new FileOutputStream("src\\data\\Object Lists\\PCs.dat"))) {
            save.writeObject(PCList);
            if (CC5e.debug) System.out.println("Saved PCList");
        } catch (IOException e) {
            System.out.println("Error writing PCList to PCs.dat");
            e.printStackTrace();
        }

    }

    // Method to create PCs, called from other classes.
    public static void createPC() {
        System.out.println("""
                
                           <>-<>-<>-<>-<>-<>-<>-<>-<>
                                -{PC Creation}-
                           <>-<>-<>-<>-<>-<>-<>-<>-<>
                   This menu will guide you through creating a PC to add
                to your copy of Combat Calculator 5e. If you ever want to
                abort this process, you can type "/cancel" to return to
                the PC Menu, or "/exit" to close the program altogether.
                Doing so will scrap the new PC and forgo saving it to your
                files.
                
                   If you make a mistake in entering any of the prompt fields,
                simply type "/back", and you will be taken back to the previous
                prompt.
                
                   Tip: Don't enter any spaces you don't want to be in the final
                product. A leading or trailing space may cause issues setting
                the values of the PC.
                
                --------------------------------------------------------------
                
                When you're ready to continue, type, "Continue". Otherwise,
                type "/back" to return to the command prompt, or "/exit" to
                close Combat Calculator 5e.
                """);

        HashMap<String, PC> makeAPC = new HashMap<String, PC>();

        // Call Commands in case the user wants to return to the Command Prompt.
        Commands returnTo = new Commands();
        Scanner makePC = new Scanner(System.in);
        String Continue = makePC.nextLine();
        while (true) {
            if (Continue.matches("(?i)Continue")) {
                System.out.println("Continuing to PC Creation.");
                break;
            } else if (Continue.matches("(?i)/exit")) {
                System.exit(0);
            } else if (Continue.matches("(?i)/back")) {
                returnTo.commandListener();
            } else {
                System.out.println("Input not recognized. Please type \"Continue\", \"/back\", or \"/exit\".");
            }
        }


        // Initialize variables as defaults.
        String newPCName = "Default PC";
        String newPCPlayer = "DM";
        String newPCCatchphrase = "I'm " + newPCName + "!";
        String newPCPlayClass = "Default Play Class";
        int newPCLevel = 1;
        String newPCPlayClass2 = "None";
        int newPCLevel2 = 0;
        int newPCMaxHP = 10;
        int newPCAC = 10;

        String allFields = "PC Name: " + newPCName + "\nPC Player: " + newPCPlayer + "\n PC Catchphrase: "
                + newPCCatchphrase + "\nPC Play Class: " + newPCPlayClass + "\n PC Level: " + newPCLevel +
                "\nPC Max HP: " + newPCMaxHP + "\nPC AC: " + newPCAC;

        // Complete Loop.
        int step = 1;
        mainProcess:
        while (true) {

            switch (step) {
                // Step 1: PCName.
                case 1 -> {
                    boolean redo = false;
                    if (!redo)
                        System.out.println("Now you will be guided through adding a PC to CC5e. To begin, we'll need a name.");
                    System.out.println("Please type the name of your PC.");
                    String PCNamePrompt = makePC.nextLine();
                    if (PCNamePrompt.matches("(?i)/back")) {
                        System.out.println("Warning: You are at the beginning of PC creation. Would you like to go back to the" +
                                " PC Menu? Type \"/back\" again to go back to the PC Menu.");
                        String back = makePC.nextLine();
                        if (back.matches("(?i)/back")) {
                            returnTo.PCCommand();
                        }
                    } else if (PCNamePrompt.matches("(?i)/exit")) {
                        System.exit(0);
                    } else if (PCNamePrompt.isBlank()) {
                        System.out.println("PC name cannot be blank.");
                        redo = true;
                    } else {
                        newPCName = PCNamePrompt;
                        for (int yn = 0; yn < 10; yn++) {
                            System.out.println("New PC Name: " + PCNamePrompt + ". Is this correct? Type \"Yes\" or \"No\"");
                            String yesOrNo = makePC.nextLine();
                            if (yesOrNo.equalsIgnoreCase("Yes")) {
                                System.out.println("PC Name recorded.");
                                // Step completed. Adds 1 to step.
                                step++;
                                break;
                            } else if (yesOrNo.equalsIgnoreCase("No")) {
                                System.out.println("Let's try again...");
                                redo = true;
                                yn = 10;
                            } else {
                                System.out.println("Input not recognized.  Please type \"Yes\" or \"No\"");
                                redo = true;
                            }
                        }
                    }
                    if (step != 1) break;
                }

                // Step 2: PCPlayerName
                case 2 -> {
                    boolean redo = false;
                    if (!redo)
                        System.out.println("Now that we have the PC's name, we need the player's. Please type the "
                                + "name of the player, or type \"/back\" to return to the previous step.");
                    if (redo) System.out.println("Please type the name of the player.");
                    String PCPlayerNamePrompt = makePC.nextLine();
                    if (PCPlayerNamePrompt.matches("(?i)/back")) {
                        System.out.println("Going back to PC Name...");
                        step--;
                    } else if (PCPlayerNamePrompt.matches("(?i)/exit")) {
                        System.exit(0);
                    } else if (PCPlayerNamePrompt.isBlank()) {
                        System.out.println("PC name cannot be blank.");
                        redo = true;
                    } else {
                        newPCPlayer = PCPlayerNamePrompt;
                        System.out.println("Player name: " + PCPlayerNamePrompt + ". Is this correct? Type \"Yes\" or \"No\"");
                        String yesOrNo = makePC.nextLine();
                        if (yesOrNo.equalsIgnoreCase("Yes")) {
                            System.out.println("Player name recorded.");
                            newPCPlayer = PCPlayerNamePrompt;
                            step++;
                            break;
                        }else if (yesOrNo.equalsIgnoreCase("No")) {
                                System.out.println("Ok, let's try it again.");
                            }
                        }
                    }
                    // Return to while loop.

                //Step 3: PCCatchphrase
                case 3 -> {
                    boolean redo = false;
                    if (!redo)
                        System.out.println("Now we have the PC's name and the player's name. Let's add a catchphrase!");
                    System.out.println("Please type the PC's catchphrase, or type \"Skip\" to skip this step and fill in the default.");
                    System.out.println("You can also type \"/exit\" to close Combat Calculator 5e, or \"/back\" to go back a step.");
                    String PCCatchphrasePrompt = makePC.nextLine();
                    if (PCCatchphrasePrompt.matches("(?i)/back")) {
                        System.out.println("Going back to player name...");
                        step--;
                        break;
                    } else if (PCCatchphrasePrompt.matches("(?i)/exit")) {
                        System.exit(0);
                    } else if (PCCatchphrasePrompt.isBlank()) {
                        System.out.println("PC Catchphrase cannot be blank. If you would like to fill in the default," +
                                "please type \"/skip\".");
                    } else if (PCCatchphrasePrompt.matches("(?i)/Skip")) {
                        step++;
                        break;
                    } else {
                        for (int yn = 0; yn < 10; yn++) {
                            newPCCatchphrase = PCCatchphrasePrompt;
                            System.out.println("PC Catchphrase recorded: " + newPCCatchphrase);
                            System.out.println("Is this catchphrase correct? Type \"Yes\" or \"No\".");
                            String yesOrNo = makePC.nextLine();
                            if (yesOrNo.equalsIgnoreCase("Yes")) {
                                newPCCatchphrase = PCCatchphrasePrompt;
                                step++;
                                break;
                            } else if (yesOrNo.equalsIgnoreCase("No")) {
                                System.out.println("Let's try again...");
                            } else {
                                System.out.println("Input not recognized. Please type \"Yes\" or \"No\"");
                                if (yn == 0) System.out.println("Too many attempts. Retrying...");
                                redo = true;
                                break;
                            }
                        }
                    }
                }
                // Step 4: playClass
                case 4 -> {
                    boolean redo = false;
                    if (!redo)
                        System.out.println("Now we have a name, a player name, and a catchphrase. Next is their class.");
                    System.out.println("Please choose (and type) a class from the following options. If the PC is multiclassed, " +
                            "this is for their level 1 class:\n" +
                            "Artificer, Barbarian, Bard, Cleric, Druid, Fighter, Monk, Paladin, Ranger, Rogue, Sorcerer, Wizard, Warlock");
                    System.out.println("If the class isn't present (such as a homebrew class), you can fill in your own entry." +
                            "Just make sure it's consistent with any of the other times you filled it in.");
                    Scanner playClassPrompt = new Scanner(System.in);
                    String entry = playClassPrompt.nextLine();
                    if (entry.matches("(?i)/back")) {
                        System.out.println("Going back to PC catchphrase...");
                        step--;
                        break;
                    } else if (entry.matches("(?i)/exit")) {
                        System.exit(0);
                    } else if (entry.isBlank()) {
                        System.out.println("PC class cannot be blank.");
                        step++;
                        redo = true;
                    } else {
                        for (int yn = 0; yn < 10; yn++) {
                            System.out.println("PC class recorded: " + entry);
                            System.out.println("Is this correct? Type \"Yes\" or \"No\".");
                            String yesOrNo = makePC.nextLine();
                            if (yesOrNo.equalsIgnoreCase("Yes")) {
                                newPCPlayClass = entry.toUpperCase();
                                step++;
                                break;
                            } else if (yesOrNo.equalsIgnoreCase("No")) {
                                System.out.println("Let's try again...");
                            } else {
                                System.out.println("Input not recognized. Please type \"Yes\" or \"No\"");
                                if (yn == 0) System.out.println("Too many attempts. Retrying...");
                                redo = true;
                                break;
                            }
                        }
                    }
                }
                // Step 5: PCLevel.
                case 5 -> {
                    boolean redo = false;
                    if (!redo)
                        System.out.println("So far, we have a name, a player's name, a catchphrase, and a class. " +
                                "Now it's time to get their level.");
                    System.out.println("Please type the PC's level as a single integer (ex. \"1\", \"12\".");
                    Scanner playClassPrompt = new Scanner(System.in);
                    String entry = playClassPrompt.nextLine();
                    // Checks for /back, goes back to PC Class/case 4 if true.
                    if (entry.matches("(?i)/back")) {
                        System.out.println("Going back to PC class...");
                        step--;
                        break;
                        // Check for /exit, exits the program if true.
                    } else if (entry.matches("(?i)/exit")) {
                        System.exit(0);
                        // Check if the entry is blank, loop to case 5 again if it is.
                    } else if (entry.isBlank()) {
                        System.out.println("PC level cannot be blank.");
                        redo = true;
                        break;
                    } else {
                        for (int yn = 0; yn < 10; yn++) {
                            System.out.println("PC level recorded: " + entry);
                            System.out.println("Is this correct? Type \"Yes\" or \"No\".");
                            String yesOrNo = makePC.nextLine();
                            if (yesOrNo.equalsIgnoreCase("Yes")) {
                                int check = Utilities.getIntFromString(entry);
                                // If Utilities.getIntFromString(entry) returns 0, catches here and repeats case 5.
                                if (check == 0) {
                                    System.out.println("Oops. It seems your input doesn't have a number. Let's try again.");
                                    redo = true;
                                    break;
                                } else if (check != 0) {
                                    System.out.println("PC Level recorded.");
                                    newPCLevel = check;
                                    step++;
                                    break;
                                }
                            } else if (yesOrNo.equalsIgnoreCase("No")) {
                                System.out.println("Let's try again...");
                            } else {
                                System.out.println("Input not recognized. Please type \"Yes\" or \"No\"");
                                if (yn == 0) System.out.println("Too many attempts. Retrying...");
                                redo = true;
                                break;
                            }

                        }
                    }
                }
                // Step 6: Ask for multiclass.
                case 6 -> {
                    boolean redo = false;
                    if (!redo)
                        System.out.println("Now that we have the first class and level, let's go over multiclassing.");
                    System.out.println("Is your PC multiclassed? Type \"Yes\" or \"No\".");
                    String yesOrNo = makePC.nextLine();
                    // If input is No, continues to Step 8.
                    if (yesOrNo.equalsIgnoreCase("No")) {
                        System.out.println("Perfect! We'll skip the next two steps.");
                        step += 3;
                        break;
                    } else if (yesOrNo.equalsIgnoreCase("Yes")) {
                        System.out.println("Very well. Let's get those details now, starting with the second class.");
                        step++;
                    } else if (yesOrNo.matches("(?i)/exit")) {
                        System.out.println("Exiting...");
                        System.exit(0);
                        // If the input is not Yes or No, restarts case 6.
                    } else {
                        System.out.println("Input not recognized. Let's try again...");
                        redo = true;
                        break;
                    }

                }
                // Multiclass: newPCClass2
                case 7 -> {
                    System.out.println("Please choose (and type) a class from the following options for the PC's second class:\n" +
                            "Artificer, Barbarian, Bard, Cleric, Druid, Fighter, Monk, Paladin, Ranger, Rogue, Sorcerer, Wizard, Warlock");
                    System.out.println("If the class isn't present (such as a homebrew class), you can fill in your own entry.\n" +
                            "Just make sure it's consistent with any of the other times you filled it in.");
                    Scanner playClassPrompt = new Scanner(System.in);
                    String entry = playClassPrompt.nextLine();
                    if (entry.matches("(?i)/back")) {
                        System.out.println("Alright. We'll go back to the previous question.");
                        step--;
                        break;
                    } else if (entry.matches("(?i)/exit")) {
                        System.exit(0);
                    } else if (entry.isBlank()) {
                        System.out.println("PC class cannot be blank.");
                        step++;
                    } else {
                        for (int yn = 0; yn < 10; yn++) {
                            System.out.println("PC class 2 recorded: " + entry);
                            System.out.println("Is this correct? Type \"Yes\" or \"No\".");
                            String yesOrNo = makePC.nextLine();
                            if (yesOrNo.equalsIgnoreCase("Yes")) {
                                newPCPlayClass2 = entry.toUpperCase();
                                step++;
                                break;
                            } else if (yesOrNo.equalsIgnoreCase("No")) {
                                System.out.println("Let's try again...");
                            } else {
                                System.out.println("Input not recognized. Please type \"Yes\" or \"No\"");
                                if (yn == 0) System.out.println("Too many attempts. Retrying...");
                                break;
                            }
                        }
                    }
                }
                // Multiclass: newPCLevel2
                case 8 -> {
                    boolean redo = false;
                    if (!redo) System.out.println("Now that we have your PC's second class, how many levels does your" +
                            " PC have in this class? Note: For now, CC5e only supports multiclassing up to 2 classes." +
                            "\nAs such, please set the second level to be the total level of all multiclasses put together " +
                            "\n(not including the level entered for the first class, which was " + newPCLevel + ").");
                    System.out.println("Please type the PC's multiclass level as a single integer (ex. \"1\", \"12\".");
                    Scanner playClassPrompt = new Scanner(System.in);
                    String entry = playClassPrompt.nextLine();
                    // Checks for /back, goes back to multiclass class/case 7 if true.
                    if (entry.matches("(?i)/back")) {
                        System.out.println("Going back to multiclass class selection...");
                        step--;
                        break;
                        // Check for /exit, exits the program if true.
                    } else if (entry.matches("(?i)/exit")) {
                        System.out.println("Exiting...");
                        System.exit(0);
                        // Check if the entry is blank, loop to case 8 again if it is.
                    } else if (entry.isBlank()) {
                        System.out.println("PC multiclass level cannot be blank.");
                        redo = true;
                        break;
                    } else {
                        for (int yn = 0; yn < 10; yn++) {
                            System.out.println("PC multiclass level recorded: " + entry);
                            System.out.println("Is this correct? Type \"Yes\" or \"No\".");
                            String yesOrNo = makePC.nextLine();
                            if (yesOrNo.equalsIgnoreCase("Yes")) {
                                int check = Utilities.getIntFromString(entry);
                                // If Utilities.getIntFromString(entry) returns 0, catches here and repeats case 8.
                                if (check == 0) {
                                    System.out.println("Oops. It seems your input doesn't have a number. Let's try again.");
                                    redo = true;
                                    break;
                                } else if (check != 0) {
                                    System.out.println("PC multiclass Level recorded.");
                                    newPCLevel2 = check;
                                    step++;
                                    break;
                                }
                            } else if (yesOrNo.equalsIgnoreCase("No")) {
                                System.out.println("Let's try again...");
                            } else {
                                System.out.println("Input not recognized. Please type \"Yes\" or \"No\"");
                                if (yn == 0) System.out.println("Too many attempts. Retrying...");
                                redo = true;
                                break;
                            }
                        }
                    }
                }
                // Step 9: maxHP
                case 9 -> {
                    boolean redo = false;
                    if (!redo)
                        System.out.println("Now that we've gotten multiclassing out of the way, let's set your PC's HP.");
                    System.out.println("Please type your PC's maximum HP as a single integer. Ex. \"13\", \"8\", \"102\".");
                    Scanner maxHPPrompt = new Scanner(System.in);
                    String entry = maxHPPrompt.nextLine();
                    // Checks for /back, goes back to PC Class/case 8 if true.
                    if (entry.matches("(?i)/back")) {
                        System.out.println("Going back to multiclass level selection...");
                        step--;
                        break;
                        // Check for /exit, exits the program if true.
                    } else if (entry.matches("(?i)/exit")) {
                        System.out.println("Exiting...");
                        System.exit(0);
                        // Check if the entry is blank, loop to case 9 again if it is.
                    } else if (entry.isBlank()) {
                        System.out.println("PC max HP cannot be blank.");
                        redo = true;
                        break;
                    } else {
                        for (int yn = 0; yn < 10; yn++) {
                            System.out.println("PC max HP recorded: " + entry);
                            System.out.println("Is this correct? Type \"Yes\" or \"No\".");
                            String yesOrNo = makePC.nextLine();
                            if (yesOrNo.equalsIgnoreCase("Yes")) {
                                int check = Utilities.getIntFromString(entry);
                                // If Utilities.getIntFromString(entry) returns 0, catches here and repeats case 9.
                                if (check == 0) {
                                    System.out.println("Oops. It seems your input doesn't have a number. Let's try again.");
                                    redo = true;
                                    break;
                                } else if (check != 0) {
                                    System.out.println("PC max HP recorded. Your PC's current HP will be automatically"
                                            + " set to their max HP for you.");
                                    newPCMaxHP = check;
                                    step++;
                                    break;
                                }
                            } else if (yesOrNo.equalsIgnoreCase("No")) {
                                System.out.println("Let's try again...");
                            } else {
                                System.out.println("Input not recognized. Please type \"Yes\" or \"No\"");
                                if (yn == 0) System.out.println("Too many attempts. Retrying...");
                                redo = true;
                                break;
                            }

                        }

                    }

                }
                // Step 10: AC
                case 10 -> {
                    boolean redo = false;
                    if (!redo)
                        System.out.println("Alright, now we're on the last of the strictly necessary steps to create"
                                + " your PC: armor class, or AC for short. \nThere will be opportunities to continue this process for" +
                                " further customization, but completing this step will complete the PC and allow you to save your" +
                                " progress.");
                    System.out.println("Please enter your PC's armor class (AC) as a single integer. Ex. \"10\", \"18\".");
                    Scanner ACPrompt = new Scanner(System.in);
                    String entry = ACPrompt.nextLine();
                    // Checks for /back, goes back to PC Class/case 8 if true.
                    if (entry.matches("(?i)/back")) {
                        System.out.println("Going back to HP...");
                        step--;
                        break;
                        // Check for /exit, exits the program if true.
                    } else if (entry.matches("(?i)/exit")) {
                        System.out.println("Exiting...");
                        System.exit(0);
                        // Check if the entry is blank, loop to case 9 again if it is.
                    } else if (entry.isBlank()) {
                        System.out.println("PC armor class cannot be blank.");
                        redo = true;
                        break;
                    } else {
                        for (int yn = 0; yn < 10; yn++) {
                            System.out.println("PC armor class recorded: " + entry);
                            System.out.println("Is this correct? Type \"Yes\" or \"No\".");
                            String yesOrNo = makePC.nextLine();
                            if (yesOrNo.equalsIgnoreCase("Yes")) {
                                int check = Utilities.getIntFromString(entry);
                                // If Utilities.getIntFromString(entry) returns 0, catches here and repeats case 9.
                                if (check == 0) {
                                    System.out.println("Oops. It seems your input doesn't have a number. Let's try again.");
                                    redo = true;
                                    break;
                                } else if (check != 0) {
                                    System.out.println("PC armor class recorded.");
                                    newPCAC = check;
                                    step++;
                                    break;
                                }
                            } else if (yesOrNo.equalsIgnoreCase("No")) {
                                System.out.println("Let's try again...");
                            } else {
                                System.out.println("Input not recognized. Please type \"Yes\" or \"No\"");
                                if (yn == 0) System.out.println("Too many attempts. Retrying...");
                                redo = true;
                                break;

                            }
                        }
                    }
                }

                //TODO: Fill in constructor, initialize new PC, ask if user wants to fill in more fields (exit if no, fill in all fields if yes)
                // Non-multiclass constructor: PC(String name, String PCPlayer, String catchphrase, String playClass, int level,
                // int maxHP, int AC)
                // Multiclass constructor: PC(String name, String PCPlayer, String playClass, int level, String playClass2, int level2,
                //              int maxHP, int AC)

                //TODO: At the end, make sure to run savePC.
                //TODO: Make sure literally every required field is filled, including ASIs, skill proficiencies, and Constructor fields.
            }
            if (step > 10) break;
        }
        if (newPCLevel2 == 0) {
            makeAPC.put(newPCName, new PC(newPCName, newPCPlayer, newPCCatchphrase, newPCPlayClass, newPCLevel,
                    newPCMaxHP, newPCAC));
        } else {
            makeAPC.put(newPCName, new PC(newPCName, newPCPlayer, newPCCatchphrase, newPCPlayClass, newPCLevel,
                    newPCPlayClass2, newPCLevel2, newPCMaxHP, newPCAC));

        }
        PC newPC = makeAPC.get(newPCName);
        newPC.savePC(makeAPC.get(newPCName));
        System.out.println("Well done! Your new PC is now registered!");
    }
}