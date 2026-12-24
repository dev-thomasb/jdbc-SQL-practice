package inventory.db;

import inventory.db.Database;
import inventory.models.Item;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

//Item Data Access Object
public class ItemDAO {
    private Connection conn;

    public ItemDAO(Connection conn) {
        this.conn = conn;
    }

    public ArrayList<Item> getAllItems() throws SQLException{
        String query = "SELECT id, name, price, quantity FROM items";
        ArrayList<Item> items = new ArrayList<>();
        try(Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(query);
            while(rs.next()) {
                Item i = new Item();
                i.setId(rs.getInt("id"));
                i.setName(rs.getString("name"));
                i.setPrice(rs.getBigDecimal("price"));
                i.setQuantity(rs.getInt("quantity"));
                items.add(i);
            }
            return items;
        }
    }

    public List<Item> findItem(String name) {
        //This type of query prevents SQL Injection
        String query = "SELECT name, price, quantity FROM items WHERE name LIKE ?";
        List<Item> items = new ArrayList<Item>();
        try (PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, "%" + name + "%");

            try (ResultSet result = stmt.executeQuery()) {
                while (result.next()) {
                    items.add(new Item(result.getInt("id"),
                            result.getString("name"),
                            result.getBigDecimal("price"),
                            result.getInt("quantity")));
                }
            }

        }
        catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }

    public void addItem(String name, BigDecimal price, int quantity) {
        String query = "INSERT INTO items (name, price, quantity) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(query)){
            ps.setString(1, name);
            ps.setBigDecimal(2, price);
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
