package inventory.db;

import java.sql.*;
import java.util.Properties;
public class Database {
    private static final String dbms = "mysql";
    private static final String serverName = "localhost";
    private static final int portNumber = 3306;
    private static final String dbName = "inventory";
    private static final String userName = "root";
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    //Establishes a Connection
    public Connection getConnection() throws SQLException {
        if (PASSWORD == null) {
            throw new IllegalStateException("Set the DB_PASSWORD env variable first");
        }

        //Must have "user" and "password" otherwise lookup isn't going to work
        Properties connectionProps = new Properties();
        connectionProps.put("user", userName);
        connectionProps.put("password", PASSWORD);

        String url = "jdbc:" + dbms + "://" + serverName + ":" + portNumber + "/" + dbName;
        Connection conn = DriverManager.getConnection(url, connectionProps);

        return conn;
    }
}
