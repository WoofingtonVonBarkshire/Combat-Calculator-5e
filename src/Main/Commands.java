package Main;
import java.util.Scanner;
import java.util.Arrays;
import java.util.ArrayList;


public class Commands {

    static boolean debug = CC5e.debug;

    public Commands() {

    }
    // Help command Strings
    static String rollCommandHelp = """ 
                            /roll: Roll some dice!
         Command format:    /roll [amount]d[size] [+/-] [modifier] [adv/disadv]
         Command example:   /roll 2d20 + 3 adv
         [amount]:      How many dice you want to roll.
         [size]:        The number of faces on the dice. Accepted: 4, 6, 8, 10, 12, 20, 100.
         [+/-]:         '+' to add the modifier, '-' to subtract the modifier.
         [modifier]:    The number to add or subtract from the result, added after all dice are rolled.
         [adv/disadv]:  Advantage (adv) or Disadvantage(disadv).
                Advantage: Rolls 2 dice instead of 1, keeping only the highest roll and tossing the other out.
                Disadvantage: Same as Advantage, but it keeps only the lowest roll.
                - For example, for 1d20 at Advantage, if the results are [5] and [13],
                  13 is kept as the roll result.
         You can opt not to fill in any of these format fields except /roll and d[size].
         """;

    static String exitCommandHelp = "/exit: This command simply closes the program.";

    static String helpCommandHelp = """ 
                        /help:
        When run alone, brings up a list of commands.
        When run with another command proceeding it (without its own slash), /help gives you information
        on that command.
        Usage:      /help [command]
        Example:    /help roll
        """;


    // Listens for commands when called.
    public void commandListener(){

        for (int c = 0; c <= 10000; c++) {
            System.out.println("Please enter a command. Type /help for help.");
            Scanner commandsListener = new Scanner(System.in);
            String command = commandsListener.nextLine();

            if (command.matches("/[hH]elp.*")) {
               if (command.matches("/[Hh]elp [Rr]oll")) {
                   System.out.println(rollCommandHelp);
               } else if (command.matches("/[Hh]elp [Ee]xit")) {
                   System.out.println(exitCommandHelp);
               } else if (command.matches("/[Hh]elp [Hh]elp")) {
                   System.out.println(helpCommandHelp);
               } else {
                   helpCommand();
               }
            }
            if (command.matches("/[eE]xit")){
                System.exit(0);
            }
            if (command.matches("/[rR]oll.*")){
                if (command.matches("/[rR]oll\\s(d|\\d|\\s)(\\d|d)(\\d|d)?.*")){
                    System.out.println("Roll command recognized: \"" + command + "\"");
                    Roll commandListenerRoll = new  Roll();
                    int result = commandListenerRoll.rollCommand(command);
                    System.out.println("Roll result: " + result + ".");
                } else {
                    if (debug) {
                        System.out.println("Roll formula not recognized in direct command output. Moving to rollCommand()");
                    }
                        rollCommand();
                }
            }
            // TODO Add a /find command for finding PCs, NPCs, Attacks, and Conditions. PCs: ArrayList PCList

        }
    }
    public void helpCommand(){
        System.out.println("Commands: /exit, /help, /roll.");
        System.out.println("You can also do '/help [command]' to get more information on a command.");
    }

    public void rollCommand(){
        Scanner rollCommandEnterCommand = new Scanner(System.in);
        Roll rollCommandEnterRoll = new Roll();
        int result;

        System.out.println("Please enter your roll.");
        System.out.println("Example roll: \"/roll 2d20 + 3 adv \"");
        String commandEnter = rollCommandEnterCommand.nextLine();
        System.out.println("Command entered: " + commandEnter + ".");
        result = rollCommandEnterRoll.rollCommand(commandEnter);
        System.out.println("Roll result: " + result + ".");











    }

}
