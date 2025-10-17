package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Repository {

    public Repository() throws SQLException {
    }

    Connection connection = DriverManager.getConnection(
        "jdbc:postgres://localhost:5432/telegram_users",
            "ivan",
            "password"
    );
}
