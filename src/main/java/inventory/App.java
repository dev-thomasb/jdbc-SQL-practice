package inventory;
import inventory.db.*;
import inventory.models.Item;
import inventory.userInput.ConsoleInput;

import java.sql.*;
import java.util.ArrayList;
import java.util.Scanner;
public class App {

    public static void main(String[] args) {

        //Establishes a new Database Object and returns the connection
        Database db = new Database();
        Scanner scn = new Scanner(System.in);
        ConsoleInput input = new ConsoleInput(scn);

        try (Connection conn = db.getConnection()) {
            ItemDAO dao = new ItemDAO(conn);
            boolean exitProgram = false;

            while (!exitProgram) {
                displayMenu();
                int choice = input.readInt("\tEnter your selection ", 0, 4);

                switch (choice) {
                    case 1 -> {
                        ArrayList<Item> items = dao.getAllItems();
                        if (items.isEmpty()) {
                            System.out.println("No items to display");
                        }
                        //For each item, toString item
                        items.forEach(item -> System.out.println(item));
                    }
                    //case 2 -> dao.addItem(dao, input);
                    //case 3 -> dao.removeItem(dao, input);
                    case 4 -> System.out.println("\tHighest total price is (coming soon)");
                    case 0 -> {
                        System.out.println("\tProgram exiting");
                        exitProgram = true;
                    }

                }
            /*do {
                displayMenu();
                int choice = readInt(scn, 0, 4);

                switch (choice) {
                    //View all items in database
                    case 1:
                        dao.viewItems();
                        break;
                    //Adds item to database
                    case 2:
                        System.out.print("\tWhat is the name of the item: ");
                        String itemName = scn.nextLine();
                        System.out.print("\tWhat is the price of the item: ");
                        double itemPrice = Double.parseDouble(scn.nextLine());
                        System.out.print("\tWhat is the quantity: ");
                        int itemQuantity = Integer.parseInt(scn.nextLine());

                        dao.addItem(itemName, itemPrice, itemQuantity);
                    break;

                    //Removes item from database & prints how many times it was deleted
                    case 3:
                        System.out.print("\tWhat is the name of the item: ");
                        String toDelete = scn.nextLine();
                        int deleted = dao.deleteItemByName(toDelete);
                        if (deleted == 0) {
                            System.out.println("\tThere was no item " + toDelete +
                                    "\n\tPlease check your spelling and/or enter a valid choice");
                        }
                        else{
                            System.out.println("\tRemoved " + deleted + " item(s) named " + toDelete);
                        }
                        break;
                    case 4:
                        System.out.println("\t Highest total price is ");
                        break;

                    case 0:
                        System.out.println("\tProgram exiting");
                        exitProgram = true;
                        break;

                    default:
                        System.out.println("Not a valid option please try again");
                }
            } while (exitProgram != true);


        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        */

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static void displayMenu() {
        System.out.println("\n\t--SCHOOL ITEM DATABASE--");
        System.out.println();
        System.out.println("\t--[1] Display items");
        System.out.println("\t--[2] Add item");
        System.out.println("\t--[3] Remove item");
        System.out.println("\t--[0] Exit program");
    }

}
