import java.util.ArrayList;

public class Run {


    public Run() {

    }

    public void runProgram() {
        Welcome();
        Roll dieRoll = new  Roll();
        Commands commands = new Commands();
       // commands.commandListener();
        commands.commandListener();

        /*
        for (int r = 0; r <= 10; r++) {
            System.out.println("Test d20 roll #" + r + ": " + dieRoll.d20Roll(5, 1, false, false));
        }
        for (int r = 0; r <= 10; r++) {
            System.out.println("Test d100 roll #" + r + ": " + dieRoll.d100Roll(0, 1, false, false));
        }
        */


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
/*
    public void test() {
        testRollCommand("Roll 1", "/roll 2d20 + 3 adv");
        testRollCommand("Roll 2", "/roll 3d100 - 2 adv");
        testRollCommand("Roll 3","/roll 1d20");
        testRollCommand("Roll 4","/roll 1d4 adv");
        testRollCommand("Roll 5", "/roll d20");
        testRollCommand("Roll 6", "/roll d20 adv");
        testRollCommand("Roll 7", "/roll 10d20 - 2 adv");
        testRollCommand("Bad Roll 1", "/roll lol");
        testRollCommand("Bad Roll 2", "/roll 2dlol");
        testRollCommand("Bad Roll 3", "/rolt");
        testRollCommand("Bad Roll 4", "/roll2d20");



    }

 */
/*
     public void testRollCommand(String name, String rollCommand) {
         Utilities test = new Utilities();
         String testString = rollCommand;

         // tTest = character to look for.
         char tTest = ' ';

         // Debug print statements
         System.out.println("--------------------");
         System.out.println("Test rolling: " + name + "; String: " + testString);
         System.out.println("Spaces found in testString: " + test.searchString(tTest, testString));
         System.out.println("Character 'd' index: " + testString.indexOf("d"));

         // Checks for a roll formula being present.
         // Check for if it has "d";
         int checkd = testString.indexOf("d");
         if (checkd == -1) {
             System.out.println("No roll formula detected: missing 'd'.");
             System.out.println("Roll formulas look like: /roll 3d20 + 2 adv");
             return;
             // Check if there's a number after d
         } else if (!testString.matches(".*d+\\d+.*")) {
             System.out.println("No roll formula detected: missing number after 'd'.");
             System.out.println("Roll formulas look like: /roll 3d20 + 2 adv");
         return;
     }  else if (!testString.matches("/roll .*")) {
             System.out.println("No roll formula detected: missing '/roll', or a space after '/roll'.");
             System.out.println("Roll formulas look like: /roll 3d20 + 2 adv");
             return;
         }

        ArrayList<Integer> testList = new ArrayList<Integer>();

        // Searching for spaces (specified in char tTest
        testList = test.searchString(tTest, testString);

        // Prints out the array containing all indexes of spaces.
        System.out.println("Printing testList: " + testList);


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

        // Initialize above variables if there's enough spaces (testList is long enough);
        intFirst = testList.get(0);
        if (testList.size() >= 2) {
            intSecond = testList.get(1);
            isIntSecond = true;
        }
        if (testList.size() >= 3) {
            intThird = testList.get(2);
            isIntThird = true;
        }
        if (testList.size() >= 4) {
            intFourth = testList.get(3);
            isIntFourth = true;
        }
        intd = testString.indexOf("d");

        // index where a 'd' was found.
        int indexAmount = intd ;

        // Get amount
         int amount;
        String amountString = testString.substring(intFirst + 1, intd);
        if (amountString.equals("")) {
            amount = 1;
        } else {
            amount = Integer.parseInt(amountString);
        }

        if (CC5e.debug) System.out.println("Amount: " + amount);

        // Get size
         String sizeString;
         int stringOnlyd;
        if (isIntSecond) {
            sizeString = testString.substring(intd + 1, intSecond);
        } else {
            stringOnlyd = testString.length();
            sizeString = testString.substring(intd + 1, stringOnlyd);
        }
        int size = Integer.parseInt(sizeString);
        if (CC5e.debug) System.out.println("Size: d" + size);

        // Get modifier
         int modValue = 0;
         if (intFourth != -1) {
             int modPos = intFourth - 1;
             modValue = Integer.parseInt(testString.substring(modPos, modPos + 1));
             boolean isNegative = false;


             int isPlus = testString.indexOf("+");
             int isMinus = testString.indexOf("-");
             if (isPlus > -1) {
                 if (isMinus == -1) {
                     System.out.println("Add modifier.");
                     isNegative = false;
                 }
             } else if (isMinus > -1) {
                 if (isPlus == -1) {
                     System.out.println("Subtract modifier.");
                     isNegative = true;
                 }
             } else if (isPlus == -1 && isMinus == -1) {
                 System.out.println("No modifier present. Default: Add");
                 isNegative = false;
             } else {
                 System.out.println("Error: Unknown modifier operator. Default: Add");
                 isNegative = false;
             }

             if (isNegative) {
                 modValue = modValue * -1;
             }
             System.out.println("modValue: " + modValue);
         }
         if (modValue == 0) System.out.println("No modifier found.");



        // Get adv/disadv
        boolean advantage = false;
        boolean disadvantage = false;

        if ((testString.length()) > 12){
            int advIndex = testString.indexOf("adv");
            int disadvIndex = testString.indexOf("disadv");
            if (advIndex != -1){
                advantage = true;
                System.out.println("At advantage.");
            } else if (disadvIndex != -1){
                disadvantage = true;
                System.out.println("At disadvantage.");
            } else {
                System.out.println("No advantage or disadvantage.");
            }
        }







    }

 */
}
