package inventory;
import inventory.db.*;
import inventory.models.Item;
import inventory.userInput.ConsoleInput;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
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
                int choice = input.readInt("\tEnter your selection ", 0, 5);

                try {
                switch (choice) {
                    case 1 -> {
                        ArrayList<Item> items = dao.getAllItems();
                        if (items.isEmpty()) {
                            System.out.println("No items to display");
                        }
                        //For each item, toString item
                        items.forEach(item -> System.out.println(item));
                    }

                    case 2 -> {
                        String name = input.readLine("\t What is the name of your item? ");
                        BigDecimal price = input.readMoney("\t What is the price of your item? ");
                        int quantity = input.readInt("\tWhat is the quantity? ", 0);
                        dao.addItem(name, price, quantity);
                    }
                    case 3 -> {
                        String name = input.readLine("\t What is the name of the item? ");
                        int rowsDeleted = dao.deleteItemByName(name);
                        if (rowsDeleted > 0) {
                            System.out.println(name + " has been deleted from " + rowsDeleted + " rows");
                        }
                        else {
                            System.out.println("No item " + name + " exists, please check your spelling");
                        }
                    }
                    case 4 -> dao.getAllItems().stream()
                            .max(Comparator.comparing(Item::getTotalPrice))
                            .ifPresentOrElse(
                                    item -> System.out.println("\tHighest total:" + item),
                                    () -> System.out.println("\tNo items to display")
                            );
                    case 5 -> {
                        String itemName = input.readLine("What is the name of the item you're trying to find?");
                        List<Item> matches = dao.findItem(itemName);

                        if (matches.isEmpty()) {
                            System.out.println("\t There are no items with " + itemName + " in the database ");
                        } else {
                            matches.forEach(item -> System.out.println(item));
                        }
                    }
                    case 0 -> {
                        System.out.println("\tProgram exiting");
                        exitProgram = true;
                    }

                }
                } catch (SQLException e) {
                    System.out.println("\tDatabase error: " + e.getMessage());
                }
            }
        } catch (SQLException e) {
            System.out.println("Could not connect to database: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
    public static void displayMenu() {
        System.out.println("\n\t--SCHOOL ITEM DATABASE--");
        System.out.println();
        System.out.println("\t--[1] Display items");
        System.out.println("\t--[2] Add item");
        System.out.println("\t--[3] Remove item");
        System.out.println("\t--[4] Display highest valued item");
        System.out.println("\t--[5] Find item");
        System.out.println("\t--[0] Exit program");
    }

}
