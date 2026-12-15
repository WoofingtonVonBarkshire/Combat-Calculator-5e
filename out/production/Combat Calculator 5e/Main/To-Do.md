

**Combat Calculator:**

* Compares 2 sides against each other.

  * Main criteria:

    * HP vs Damage
    * +to hit vs AC
    * Initiative rolls (Does one side have much higher modifiers?)
    * Damage types vs res/imms/vulns
    * Challenged saves vs saving throws
    * Action Economy (maybe count LA as a half action)
    * Favored moves vs enemy's defenses
    * Range vs range (is one significantly higher than the other?)
    * Range vs speed (can one just kite the other endlessly?)
  * Extra criteria:

    * Combat skills (Stealth vs Perception, Athletics vs Athletics/Acrobatics)
    * Arena size (Small area vs AoE?)





**---={Completed Features}=---**



* /roll command



**--={Bugs to Fix}=---**



* \[ ] Bug: Fix crash when "/roll d20 + adv"
* \[ ] Bug: crash when "/roll d20 adv disadv"







**---={Planned Features}=---**



* Roll.class

  * \[x] Adv/Disadv cancel out (use OR expression)
  * \[ ] Adv/Disadv considers conditions
  * \[x] Adv/Disadv for dice other than d20.
  * \[ ] See if you can reduce the amount of code eventually.
* Attacks.class

  * \[ ] Dice roll formulas hooked up to Roll.damageRoll()
  * \[ ] Modifiers to add to attacks and damage rolls
  * \[ ] Damage types

    * \[ ] (opt) color each damage type! Windows 11 cmd should support color, and Java can print color. This may require a damage type class, or just a function within Attacks.class
  * \[ ] Attacks that challenge a saving throw instead of making an attack roll
  * \[ ] Create basic attacks:

    * \[ ] Simple Weapons
    * \[ ] Martial Weapons
    * \[ ] Unarmed/Natural Weapons
    * \[ ] (Optional) Improvised Weapons
    * \[ ] Basic cantrips (Eldritch Blast, Firebolt, etc)
* SavingThrow.class

  * // Like attacks, but for anything that's primarily a saving throw (doesn't use an attack roll)
  * \[ ] toString to put the saving throw in plaintext
  * \[ ] Fields:

    * String name
    * boolean causeDamage
    * boolean causeCondition
    * double damageOnSave
    * 
* Damage.class

  * \[ ] Damage types
  * \[ ] Damage roll function (maybe just plugs into /roll)
  * \[ ] Function to feed in Attack, feed in PlayerCharacter, roll damage and apply to health.



* Conditions.class

  * \[ ] Method for each condition
  * \[ ] In Roll.class: plug in conditions by having Conditions be able to flip adv or disadv true.

    * When adv and disadv are both true, neither is true, using an OR statement.



* PC.class

  * \[x] Add all required fields
  * \[x] toString that describes all fields, and maybe gives a catchphrase
  * \[ ] Subclass and multiclass support
  * \[ ] Add attack function

    * \[ ] Will require attacks class
    * \[ ] # of attacks
  * \[ ] Levels

    * \[ ] Calculate proficiency bonus as a function of level
    * \[ ] (Eventually) calculate spell slots as a function of level
  * \[ x Add ability scores as an Array 0-5 (STR, DEX, CON, INT, WIS, CHA)
  * \[ ] Resistances, vulnerabilities, and immunities
  * \[x] Death saves function

    * \[ x] Nat 20s
  * \[ ] Status effects function (if a status effect is applied, should automatically apply to other rolls

    * Add the actual effects later. For now, just make a place to plug them in. Probably using Strings.
  * \[ ] Calculate modifiers based on ability scores and proficiency bonus
  * \[ ] Calculate and roll saving throws
  * \[ ] Favorite Move field
  * Fills in an attack, ability, or spell that the player is most likely to use/spam.
  * Ex. Hus Lynn's Eldritch Blast, Pipil's +1 Crossbow, Cole's Embershot, Amanda's Bracers of Force
  * \[x] Catch phrase field





* NPC.class

  * Much the same as PlayerCharacter, but CR instead of level, death saves are optional not required, and



* Spell Class

  * challenge saving throws.

