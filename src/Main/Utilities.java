package Main;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Utilities {

    public Utilities() {

    }


    // A method for returning an array of all indexes of a specific char within a string.
    public ArrayList<Integer> searchString(char lookFor, String lookThru){
        ArrayList<Integer> list = new ArrayList<>();
        list.clear();
        int lt = lookThru.length();
        int c;
        for (c = 0; c < lt; c++){
            char found = lookThru.charAt(c);
            if (found == lookFor){
                list.add(c);
            }
            }
        return list;
        }
    public void debugStatement(String varName, int variable){
        if (CC5e.debug) System.out.println("Debug "+ varName + ": " + variable);
    }
    public void debugStatement(String varName, double variable){
        if (CC5e.debug) System.out.println("Debug " + varName + ": " + variable);
    }
    public void debugStatement(String varName, String variable){
        if (CC5e.debug) System.out.println("Debug " + varName + ": " + variable);
    }
    public void debugStatement(String varName,char variable){
        if (CC5e.debug) System.out.println("Debug " + varName + ": " + variable);
    }
    public void debugStatement(String varName, boolean variable){
        if (CC5e.debug) System.out.println("Debug " + varName + ": " + variable);
    }

    public int readAttributes(int[] attributes){

        return 0;
    }

    public int getSkills(boolean[] skillProficiencies, boolean[] skillExpertises){

        return 0;
    }

    }



