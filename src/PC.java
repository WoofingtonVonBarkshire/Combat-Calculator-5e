import java.util.Arrays;
import java.util.ArrayList;

public class PC {

String PCName;
String PCPlayer;
String PCCatchphrase;
String PCClass;
int PCLevel;
int PCHP;
int PCmaxHP;
int PCAC;
int PCInitiative;

ArrayList<Attack> PCAttacks;

int[] attributes;
int[] saveProficiencies;

boolean[] skillProficiencies;
boolean[] skillExpertises;

ArrayList<PC> PCList = new ArrayList<>();






public PC(String name, String player, String catchphrase, String playClass, int level, int HP, int maxHP, int AC,
          int Initiative){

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
    boolean isAlive = true;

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
            ".\n Ability scores: STR " + this.attributes[0] + ", DEX " + this.attributes[1] + ", CON " + this.attributes[2] +
            ", WIS " + this.attributes[3] + ", INT " + this.attributes[4] + ", CHA " + this.attributes[5] + ".";
}

}
