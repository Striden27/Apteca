package dao;

import models.Incoming;
import utils.DatabaseConnection;

import java.sql.*;
import java.time.LocalDate;

public class IncomingDAO {

    public boolean addIncoming(int productId, int quantity, LocalDate expirationDate) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);

            // Вставить запись в incoming
            String sqlIncoming = "INSERT INTO incoming (product_id, quantity, expiration_date) VALUES (?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(sqlIncoming)) {
                stmt.setInt(1, productId);
                stmt.setInt(2, quantity);
                stmt.setDate(3, Date.valueOf(expirationDate));
                stmt.executeUpdate();
            }

            // Обновить total_quantity в products
            String sqlUpdate = "UPDATE products SET total_quantity = total_quantity + ? WHERE id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sqlUpdate)) {
                stmt.setInt(1, quantity);
                stmt.setInt(2, productId);
                stmt.executeUpdate();
            }

            conn.commit();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            return false;
        } finally {
            if (conn != null) {
                try { conn.setAutoCommit(true); } catch (SQLException e) { e.printStackTrace(); }
            }
        }
    }
}