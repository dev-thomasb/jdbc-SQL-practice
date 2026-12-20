package inventory;
import inventory.db.*;

import java.sql.*;
import java.util.Scanner;
public class App {

    public static void main(String[] args) {

        //Establishes a new Database Object and returns the connection
        Database db = new Database();

        try (Connection conn = db.getConnection()) {
            Scanner scn = new Scanner(System.in);
            ItemDAO dao = new ItemDAO(conn);

            int choice;
            do {
                displayMenu();
                choice = Integer.parseInt(scn.nextLine());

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

                    case 0:
                        System.out.println("\tProgram exiting");
                        break;

                    default:
                        System.out.println("Not a valid option please try again");
                }
            } while (choice != 0);
        }
        catch (SQLException e) {
            e.printStackTrace();
        }


    }

    public static void displayMenu() {
        System.out.println("\n\t--SCHOOL ITEM DATABASE--");
        System.out.println();
        System.out.println("\t--[1] Display items");
        System.out.println("\t--[2] Add item");
        System.out.println("\t--[3] Remove item");
        System.out.println("\t--[0] Exit program");
        System.out.print("\t Enter your selection: ");
    }
}
