package Main;

import java.io.Serial;
import java.util.HashMap;
import java.util.Arrays;
import java.util.ArrayList;
import java.io.Serializable;


public class Creature implements Serializable {
    @Serial
    private static final long serialVersionUID = 31851202118519L;

    public String name;
    public String catchphrase;
    public String playClass;
    public int level;
    public String playClass2 = "None";
    public int level2 = 0;

    public int HP;
    public int maxHP;
    public int AC;
    // Get a default for Initiative to save some space. Have a getAbilityMod
    // method that feeds in the ArrayList and the 3-letter string (STR, DEX).
    public int initiative;
    public int speed = 30;

    public String creatureType;

    // Sizes: (T)iny, (S)mall, (M)edium, (L)arge, (H)uge, (G)argantuan
    public char creatureSize;

    public HashMap<String, Attack>  attacks;
    public Attack favoredAttack;

    // 0: STR, 1: DEX, 2: CON, 3: INT, 4: WIS, 5: CHA
    public int[] abilityScores;
    public int[] saveProficiencies = new int[6];

    //
    // Skills order: (0)Acrobatics, (1)Animal Handling, (2)Arcana, (3)Athletics, (4)Deception, (5)History, (6)Insight,
    // (7)Intimidation, (8)Investigation, (9)Medicine, (10)Nature, (11)Perception, (12)Performance, (13)Religion,
    // (14)Sleight of Hand, (15)Stealth, (16)Survival.
    // If proficient, add to proficiencies. If expertise, add to both.
    boolean[] skillProficiencies = new boolean[17];
    boolean[] skillExpertises = new boolean[17];

    public boolean isAlive = true;

    // Only conditions present in the ArrayList should affect rolls, searchable by String.
    public ArrayList<String> conditions = new ArrayList<>();

    // List of ALL creatures. Should have String: Name, Creature (PC or NPC)
    public HashMap<String, Creature> creatureList = new HashMap<>();

    // }<>----{CONSTRUCTOR}----<>{
    // Stock creature, no classes.
    public Creature(String name, int maxHP, int AC){
       HP = maxHP;

    }

    // }<>----{CONSTRUCTOR}----<>{
    // Stock player, no multiclass.

    public Creature (String name, String playClass, int level,int maxHP,int AC){
        this.name = name;
        this.playClass = playClass;
        this.level = level;
        this.maxHP = maxHP;
        this.AC = AC;
        HP = maxHP;
        this.abilityScores = new int[6];
        this.saveProficiencies = new int[6];
        this.skillProficiencies = new boolean[6];
        this.skillExpertises = new boolean[6];
    }

    // }<>----{CONSTRUCTOR}----<>{
    // Stock player, multiclassed once allowed.
    public Creature (String name, String playClass, int level, String playClass2, int level2, int maxHP, int AC){
        this.name = name;
        this.playClass = playClass;
        this.level = level;
        this.maxHP = maxHP;
        this.AC = AC;
        this.playClass2 = playClass2;
        this.level2 = level2;
        HP = maxHP;
    }




}
