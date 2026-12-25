package Main;
import java.util.ArrayList;

public class Run {


    public Run() {

    }

    public void runProgram() {
        Welcome();
        Roll dieRoll = new  Roll();
        Commands commands = new Commands();





        // Activate command listener
        commands.commandListener();


    }


    public void Welcome() {
        System.out.println("Starting Combat Calculator 5e....");
        System.out.print("""
                
                   __________
                  /\\         \\
                 /()\\   ()    \\
                /    \\_________\\
                \\    /()       /
                 \\()/    ()   /
                  \\/_______()/
                
                [][][][][][][][][][][][]
                
                <<    Welcome to    >>
                {{Combat Calculator 5e}}
                """);
                System.out.println("     Version " + CC5e.version);

                System.out.println("""
                [][][][][][][][][][][][]
                
                  The purpose of this program is to assist DMs in calculating
                combat difficulty using the health, damage outputs, and roll
                formulas of both sides!
                
                  Note: Combat Calculator 5e does not factor in player decisions,
                special abilities, unforeseen circumstances and rulings, spur
                of the moment decisions, or table rules. This program's purpose
                is to be a helpful tool, but your real table results may vary.
                """);

    }

    public void test() {
     Attack club = new Attack("Club", "1d4", "bludgeoning", "STR", false,
             5, 5);
     System.out.println(club);
     Attack lightCrossbow = new Attack("Light Crossbow", "1d8", "piercing", "DEX",
             false, 80, 120);
     System.out.println(lightCrossbow);

     //(String name, String player, String catchphrase, String playClass, int level, int HP, int maxHP, int AC,
        //          int Initiative)
     PC husLynn = new PC("Hus Lynn", "Riley", "I'm Hus Lynn!", "WARLOCK", 9, 72, 17);
     husLynn.abilityScores[0] = 12;
     husLynn.abilityScores[1] = 18;
     husLynn.abilityScores[2] = 14;
     husLynn.abilityScores[3] = 14;
     husLynn.abilityScores[4] = 14;
     husLynn.abilityScores[5] = 19;
     Utilities.getInitiative(husLynn);
     System.out.println(husLynn);
     husLynn.savePC(husLynn);
     System.out.println(husLynn.getPCList());


   }


}
