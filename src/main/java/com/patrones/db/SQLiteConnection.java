package com.patrones.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class SQLiteConnection {

    private static volatile SQLiteConnection INSTANCE;
    private Connection connection;

    private SQLiteConnection() {
        try {
            Class.forName("org.sqlite.JDBC");
            connection = DriverManager.getConnection("jdbc:sqlite:pizzas.db");
            connection.setAutoCommit(false);
            try (Statement st = connection.createStatement()) {
                st.execute("PRAGMA foreign_keys = ON");
            }
            createTables();
        } catch (Exception e) {
            throw new RuntimeException("Error initializing SQLite connection", e);
        }
    }

    public static SQLiteConnection getInstance() {
        if (INSTANCE == null) {
            synchronized (SQLiteConnection.class) {
                if (INSTANCE == null) {
                    INSTANCE = new SQLiteConnection();
                }
            }
        }
        return INSTANCE;
    }

    public Connection getConnection() {
        return connection;
    }

    private void createTables() throws SQLException {
        try (Statement st = connection.createStatement()) {
            st.executeUpdate("CREATE TABLE IF NOT EXISTS pizza ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "name TEXT NOT NULL, "
                    + "with_cerdo INTEGER DEFAULT 0, "
                    + "with_jamon INTEGER DEFAULT 0, "
                    + "with_pepperoni INTEGER DEFAULT 0, "
                    + "with_tocineta INTEGER DEFAULT 0, "
                    + "with_pollo INTEGER DEFAULT 0, "
                    + "with_tomate INTEGER DEFAULT 0, "
                    + "with_pimenton INTEGER DEFAULT 0, "
                    + "with_maiz INTEGER DEFAULT 0, "
                    + "with_jalapeno INTEGER DEFAULT 0, "
                    + "with_champinon INTEGER DEFAULT 0, "
                    + "with_pina INTEGER DEFAULT 0, "
                    + "with_cebolla INTEGER DEFAULT 0, "
                    + "with_oregano INTEGER DEFAULT 0, "
                    + "with_cheddar INTEGER DEFAULT 0, "
                    + "with_pepinillos INTEGER DEFAULT 0"
                    + ");");

            connection.commit();
        }

        ensurePizzaColumns();
    }

    private void ensurePizzaColumns() throws SQLException {
        String[] columns = {
                "with_cerdo", "with_jamon", "with_pepperoni", "with_tocineta", "with_pollo",
                "with_tomate", "with_pimenton", "with_maiz", "with_jalapeno", "with_champinon",
                "with_pina", "with_cebolla", "with_oregano", "with_cheddar", "with_pepinillos"
        };
        for (String column : columns) {
            String ddl = "ALTER TABLE pizza ADD COLUMN " + column + " INTEGER DEFAULT 0";
            try (Statement st = connection.createStatement()) {
                st.executeUpdate(ddl);
                connection.commit();
            } catch (SQLException e) {
                connection.rollback();
                if (!isDuplicateColumnError(e)) {
                    throw e;
                }
            }
        }
    }

    private boolean isDuplicateColumnError(SQLException e) {
        String message = e.getMessage();
        return message != null && message.toLowerCase().contains("duplicate column name");
    }

    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
