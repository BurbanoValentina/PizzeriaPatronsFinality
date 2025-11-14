package com.patrones.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.patrones.db.SQLiteConnection;
import com.patrones.model.Pizza;

public class PizzaDAO {

    private final Connection conn;

    public PizzaDAO() {
        this.conn = SQLiteConnection.getInstance().getConnection();
    }

    public int save(Pizza pizza) throws SQLException {
        String sql = "INSERT INTO pizza(" +
                "name, " +
                "with_cerdo, with_jamon, with_pepperoni, with_tocineta, with_pollo, " +
                "with_tomate, with_pimenton, with_maiz, with_jalapeno, with_champinon, " +
                "with_pina, with_cebolla, with_oregano, with_cheddar, with_pepinillos" +
                ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, pizza.getName());
            ps.setBoolean(2, pizza.isWithCerdo());
            ps.setBoolean(3, pizza.isWithJamon());
            ps.setBoolean(4, pizza.isWithPepperoni());
            ps.setBoolean(5, pizza.isWithTocineta());
            ps.setBoolean(6, pizza.isWithPollo());
            ps.setBoolean(7, pizza.isWithTomate());
            ps.setBoolean(8, pizza.isWithPimenton());
            ps.setBoolean(9, pizza.isWithMaiz());
            ps.setBoolean(10, pizza.isWithJalapeno());
            ps.setBoolean(11, pizza.isWithChampinon());
            ps.setBoolean(12, pizza.isWithPina());
            ps.setBoolean(13, pizza.isWithCebolla());
            ps.setBoolean(14, pizza.isWithOregano());
            ps.setBoolean(15, pizza.isWithCheddar());
            ps.setBoolean(16, pizza.isWithPepinillos());
            ps.executeUpdate();
            conn.commit();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        }
        return -1;
    }
}
