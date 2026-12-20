package inventory.db;

import inventory.db.Database;
import java.sql.*;

//Item Data Access Object
public class ItemDAO {
    private Connection conn;

    public ItemDAO(Connection conn) {
        this.conn = conn;
    }

    public void viewItems() {
        String query = "SELECT name, price, quantity FROM items";
        try (Statement stmt = conn.createStatement()) {
            ResultSet result = stmt.executeQuery(query);

            System.out.println("\n\t---------------");
            System.out.println("\tITEMS");
            while (result.next()) {
                String itemName = result.getString("name");
                double itemPrice = result.getDouble("price");
                int itemQuantity = result.getInt("quantity");

                System.out.println("\tItem: " + itemName + " || "
                + "Price: " + itemPrice + " || "
                + "Quantity: " + itemQuantity);
            }
            System.out.println("\t---------------");
        }
        catch(SQLException e) {
            e.printStackTrace();
        }
    }

    public void findItem(String name) {
        //This type of query prevents SQL Injection
        String query = "SELECT name, price, quantity FROM items WHERE name LIKE ?";
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, name);

            try (ResultSet result = stmt.executeQuery()) {
                while (result.next()) {
                    String itemName = result.getString("name");
                    double itemPrice = result.getDouble("price");
                    int itemQuantity = result.getInt("quantity");

                    System.out.println("Item: " + itemName + " "
                            + "Price: " + itemPrice + " "
                            + "Quantity: " + itemQuantity);
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        //Newline
        System.out.println();
    }

    public void addItem(String name, double price, int quantity) {
        String query = "INSERT INTO items (name, price, quantity) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(query)){
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, quantity);
            ps.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int deleteItemByName(String name) throws SQLException{
        String query = "DELETE FROM items WHERE name = ?";

        try(PreparedStatement ps = conn.prepareStatement(query)) {
            ps.setString(1, name);

            //returns the amount of rows deleted
            return ps.executeUpdate();
        }

    }
}
