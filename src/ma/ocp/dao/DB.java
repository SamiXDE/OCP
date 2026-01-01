package ma.ocp.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DB {

    // Modifie user/password si besoin
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/gestions_ocps?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws Exception {
        // driver mysql-connector-j
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
