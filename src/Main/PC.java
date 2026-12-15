package Main;

import java.util.Arrays;
import java.util.ArrayList;

public class PC {

String PCName;
String PCPlayer;
String PCCatchphrase;
String PCClass;
int PCLevel;
String PCClass2 = "none";
int PCLevel2 = 0;
int PCHP;
int PCmaxHP;
int PCAC;
int PCInitiative;
Attack PCfavoredAttack;

ArrayList<Attack> PCAttacks;

int[] attributes;
int[] saveProficiencies;

boolean[] skillProficiencies;
boolean[] skillExpertises;

// Death saves and living status
boolean isAlive;
boolean isDying;
int deathSaveFailures;
int deathSaveSuccesses;

ArrayList<String> conditions = new ArrayList<>();

ArrayList<PC> PCList = new ArrayList<>();


    // For non-multiclassed PCs
    public PC(String name, String player, String catchphrase, String playClass, int level, int HP, int maxHP, int AC,
              int Initiative) {

        PCName = name;
        PCPlayer = player;
        PCCatchphrase = catchphrase;
        PCClass = playClass;
        PCLevel = level;
        PCHP = HP;
        PCmaxHP = maxHP;
        PCAC = AC;
        PCInitiative = Initiative;

        // Quickly assign HP to max HP, until it's changed.
        HP = maxHP;

        // Attributes order: STR, DEX, CON, WIS, INT, CHA
        attributes = new int[6];
        saveProficiencies = new int[6];

        // Skills order: (0)Acrobatics, (1)Animal Handling, (2)Arcana, (3)Athletics, (4)Deception, (5)History, (6)Insight,
        // (7)Intimidation, (8)Investigation, (9)Medicine, (10)Nature, (11)Perception, (12)Performance, (13)Religion,
        // (14)Sleight of Hand, (15)Stealth, (16)Survival.
        // If proficient, add to proficiencies. If expertise, add to both.
        skillProficiencies = new boolean[17];
        skillExpertises = new boolean[17];

        //Are they counted amongst the living?
        isAlive = true;
        isDying = false;
        deathSaveSuccesses = 0;
        deathSaveFailures = 0;


        //Attacks
        PCAttacks = new ArrayList<Attack>();
        PCfavoredAttack = null;

        // Add PC to PC list:
        PCList.add(this);
    }

// For multiclassed PCs:
public PC(String name, String player, String catchphrase, String playClass, int level, String playClass2, int level2,
          int HP, int maxHP, int AC, int Initiative){

    PCName = name;
    PCPlayer = player;
    PCCatchphrase = catchphrase;
    PCClass = playClass;
    PCLevel = level;
    PCClass2 = playClass2;
    PCLevel2 = level2;
    PCHP = HP;
    PCmaxHP = maxHP;
    PCAC = AC;
    PCInitiative = Initiative;


    // Quickly assign HP to max HP, until it's changed.
    HP = maxHP;

    // Attributes order: STR, DEX, CON, WIS, INT, CHA
    attributes = new int[6];
    saveProficiencies = new int[6];

    // Skills order: (0)Acrobatics, (1)Animal Handling, (2)Arcana, (3)Athletics, (4)Deception, (5)History, (6)Insight,
    // (7)Intimidation, (8)Investigation, (9)Medicine, (10)Nature, (11)Perception, (12)Performance, (13)Religion,
    // (14)Sleight of Hand, (15)Stealth, (16)Survival.
    // If proficient, add to proficiencies. If expertise, add to both.
    skillProficiencies = new boolean[17];
    skillExpertises = new boolean[17];

    //Are they counted amongst the living?
    isAlive = true;
    isDying = false;
    deathSaveSuccesses = 0;
    deathSaveFailures = 0;


    //Attacks
     PCAttacks = new ArrayList<Attack>();

    // Add PC to PC list:
    PCList.add(this);

}


public String toString(){

    String attributesList = Arrays.toString(attributes);
    String saveProfList = Arrays.toString(saveProficiencies);
    String skillList = Arrays.toString(skillProficiencies);
    String skillExpertiseList = Arrays.toString(skillExpertises);

    return "<<Player Character: " + PCName + ">>\n Played by: " + PCPlayer + "! \n Catchphrase: " + PCCatchphrase + "\n Class: " + PCClass + " " + PCLevel
           + "\n HP: " + PCHP + "/" + PCmaxHP + ".\n AC: " + PCAC + ", Initiative mod: " + PCInitiative +
            ".\n Ability scores: STR " + attributes[0] + ", DEX " + attributes[1] + ", CON " + attributes[2] +
            ", WIS " + attributes[3] + ", INT " + attributes[4] + ", CHA " + attributes[5] + ".";
}

// Add attacks
public void addAttack(Attack attackToAdd){
    this.PCAttacks.add(attackToAdd);
}

// Death Saves
    public void deathSaves(PC dyingPC){
    Roll deathSaves = new Roll();

    if (isDying){
        PCHP = 0;
        if (deathSaveSuccesses > 3 &&  deathSaveFailures > 3) {
            int result = deathSaves.rollDeathSave(this);
            if (result >= 10 &&  result < 20) {
                deathSaveSuccesses++;
            }
                // TODO: Hook up to crits better. 20 can happen from modifiers. Perhaps feed in the mod and subtr. for nat rolls.
            if (result == 20){
                this.isDying = false;
                this.PCHP = 1;
                deathSaveSuccesses = 0;
                deathSaveFailures = 0;
                System.out.println("Nat 20 death save! " + PCName + " pops back up at 1hp.");
            }
            if (result >= 9) {
                deathSaveFailures++;
            }
            if (result == 1) {
                deathSaveFailures += 2;
            }
            if (deathSaveFailures >= 3) {
                    PCDeath(this, "Failed death saves.");
                }
            if  (deathSaveSuccesses >= 3) {
                    isDying = false;
                    deathSaveSuccesses = 0;
                    deathSaveFailures = 0;
                    System.out.println("PC " + PCName + " succeeded their death saves!");
            }
        }

    } else {
        System.out.println("PC " + PCName + "is not dying. No death saves required.");
    }
    }

    public void PCDeath(PC deadPC, String reason){

    System.out.println("PC " + deadPC + " has died. Cause: " + reason);
    isAlive = false;
    }
}
