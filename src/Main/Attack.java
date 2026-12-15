package Main;

import java.util.ArrayList;
import java.util.Arrays;

public class Attack {

    String attackName;
    String firstDamageRoll;
    String secondDamageRoll;
    String firstDamageType;
    String secondDamageType;
    String abilityScore1;
    // Fill this in if the weapon/attack is Versatile.
    String abilityScore2;
    // If the attack causes a saving throw, fill this in.
    boolean hasSavingThrow;
    // For now, appliesCondition is a String. Conditions class coming later.

    String appliesCondition;

    // Range in feet. attackRange1 = normal range, attackRange2 = extreme range. If melee attack, feed reach into both.
    int attackRange1;
    int attackRange2;

    ArrayList<Attack> AttackList = new  ArrayList<>();


    // Basic attack structure: One damage type, one ability. Ex. 1d8 + STR slashing damage.

    public Attack(String name, String damageRoll1, String damageType1, String ability1, boolean hasSave, int range1, int range2) {
        attackName = name;
        firstDamageRoll = damageRoll1;
        secondDamageRoll = "N/A";
        firstDamageType = damageType1;
        secondDamageType = "N/A";
        abilityScore1 = ability1;
        abilityScore2 = "N/A";
        hasSavingThrow = hasSave;
        attackRange1 = range1;
        attackRange2 = range2;

        AttackList.add(this);
    }

    // Attack with two damage rolls and types, one ability, no saves. Ex. 1d8 + STR slashing damage plus 1d6 fire damage.
    public Attack(String name, String damageRoll1, String damageType1, String damageRoll2, String damageType2,
                  String ability, boolean hasSave) {
        attackName = name;
        firstDamageRoll = damageRoll1;
        firstDamageType = damageType1;
        secondDamageRoll = damageRoll2;
        secondDamageType = damageType2;
        abilityScore1 = ability;
        abilityScore2 = "N/A";
        hasSavingThrow = hasSave;

        AttackList.add(this);
    }

    // Attack with one damage roll, and two possible abilities. Ex. 1d6 + STR/DEX piercing damage.
    public Attack(String name, String damageRoll, String damageType1, String ability1, String ability2, boolean hasSave){
        attackName = name;
        firstDamageRoll = damageRoll;
        firstDamageType = damageType1;
        secondDamageRoll = "N/A";
        secondDamageType = "N/A";
        abilityScore1 = ability1;
        abilityScore2 = ability2;
        hasSavingThrow = hasSave;

        AttackList.add(this);

    }

    // Attack with two damage rolls, and two possible abilities. Ex. 1d6 + STR/DEX piercing damage, plus 1d6 fire damage.
    public Attack(String name, String damageRoll1, String damageType1, String damageRoll2, String damageType2,
                  String ability1, String ability2, boolean hasSave) {
        attackName = name;
        firstDamageRoll = damageRoll1;
        firstDamageType = damageType1;
        secondDamageRoll = damageRoll2;
        secondDamageType = damageType2;
        abilityScore1 = ability1;
        abilityScore2 = ability2;
        hasSavingThrow = hasSave;

        AttackList.add(this);
    }




    public String toString() {

        if (secondDamageRoll.equals("N/A")) {
            if (abilityScore2.equals("N/A")) {
                return "Attack name: " + attackName + ".\n" +
                        "Damage: " + firstDamageRoll + " + " + abilityScore1 + " " + firstDamageType + " damage.";
            } else if (!abilityScore2.equals("N/A")) {
                return "Attack name: " + attackName + ".\n" +
                        "Damage: " + firstDamageRoll + " + " + abilityScore1 + "/" + abilityScore2 + " " + firstDamageType + " damage, plus " +
                        secondDamageRoll + " " + secondDamageType + " damage.";
            }

        } else if (!secondDamageRoll.equals("N/A")) {
            if (abilityScore2.equals("N/A")) {
                return "Attack name: " + attackName + ".\n" +
                        "Damage: " + firstDamageRoll + " + " + abilityScore1 + " " + firstDamageType + " damage, plus " +
                        secondDamageRoll + " " + secondDamageType + " damage.";
            } else if (!abilityScore2.equals("N/A")) {
               return "Attack Name: " + attackName + ".\n" +
                        "Damage: " + firstDamageRoll + " + " + abilityScore1 + "/" + abilityScore2 + " " + firstDamageType +
                        " damage, plus " + secondDamageRoll + " " + secondDamageType + " damage.";
            } else {
                return "Attack name: " + attackName + ". Damage: " + firstDamageType + " " + abilityScore1 + ".";
            }


        }


        return "(e) Attack name: " + attackName + ". Damage: " + firstDamageType + " " + abilityScore1 + ".";
}
}