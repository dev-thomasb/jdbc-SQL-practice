package inventory.userInput;

import java.math.BigDecimal;
import java.util.Scanner;
//Makes filtering and validating userInput more modular
public class ConsoleInput {
    private static Scanner scn;

    public ConsoleInput(Scanner scn) {
        this.scn = scn;
    }

    //Returns any integer and reprints prompt if invalid response
    public int readInt(String text) {
        while(true) {
            //Prints the question
            System.out.print(text);
            try{
                return Integer.parseInt(scn.nextLine().trim());
            }
            catch(NumberFormatException nfe) {
                System.out.println("\tPlease enter a valid integer");
            }
        }
    }

    //Returns any integer within provided range
    public int readInt(String text, int min, int max) {
        while(true) {
            try {
                int choice = readInt(text);
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.println("\tPlease enter a valid integer between " + min + "-"  + max);
            }
            catch (NumberFormatException nfe) {
                System.out.println("\tPlease enter a valid integer");
            }
        }
    }
    //Reads int with just a minimum value
    public int readInt(String text, int min) {
        return readInt(text, min, Integer.MAX_VALUE);
    }

    public double readDouble(String text) {
        while(true) {
            System.out.print(text);
            try {
                return Double.parseDouble(text.trim());
            }
            catch (NumberFormatException nfe) {
                System.out.println("\tPlease enter a valid decimal number");
            }
        }
    }

    public String readLine(String text) {
        while(true) {
            System.out.print(text);
            String s = scn.nextLine().trim();
            if(!s.isEmpty()) {
                return s;
            }
            System.out.println("\t This can't be empty");
        }
    }

    //Better for money values
    public BigDecimal readMoney(String text) {
        while(true) {
            System.out.print(text);
            try {
                BigDecimal value = new BigDecimal(scn.nextLine().trim());
                if (value.signum() < 0) {
                    System.out.println("\tPrice can't be negative");
                }
                else if (value.scale() > 2) {
                    System.out.println("\tUse at most 2 decimal places");
                }
                else {
                    // 5 -> 5.00
                    return value.setScale(2);
                }
            }
            catch (NumberFormatException e) {
                System.out.println("\tPlease enter a valid price (e.g. 4.99)");
            }
        }
    }
}

