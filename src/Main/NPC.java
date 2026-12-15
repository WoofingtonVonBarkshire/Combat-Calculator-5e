package Main;
import java.util.ArrayList;
import java.util.Arrays;

public class NPC {

String NPCName;

String NPCsource;

int NPCchallengeRating;


int NPCHP;
int NPCmaxHP;
int NPCAC;
int NPCInitiative;

ArrayList<Attack> NPCAttacks;

int[] attributes;
int[] saveProficiencies;

boolean[] skillProficiencies;
boolean[] skillExpertises;

boolean isAlive;

ArrayList<String> conditions = new ArrayList<>();

ArrayList<NPC> NPCList = new ArrayList<>();

// Optional:
String NPCClass;
int NPCLevel;
String NPCCatchPhrase;

boolean isDying;
int deathSaveFailures;
int deathSaveSuccesses;


// Standard NPC: No class levels, death saves, or catchphrases.
public NPC(String name, String source, int CR, int HP, int maxHP, int AC, int initiative){
    NPCName = name;
    NPCsource = source;
    NPCchallengeRating = CR;
    NPCHP = HP;
    NPCmaxHP = maxHP;
    NPCAC = AC;
    NPCInitiative = initiative;

    //Assign HP to maxHP, until it's changed.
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

    // Are they counted amongst the living?
    isAlive = true;

    // Attacks
    NPCAttacks = new ArrayList<>();
    // Add NPC to NPC list:
    NPCList.add(this);
}


}
