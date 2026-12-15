package com.snakegame.db;

import java.sql.*;

public class ScoreRepository {
    private static final String URL = "jdbc:h2:./snakegame_db";
    private static final String USER = "sa";
    private static final String PASS = "";

    public ScoreRepository() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS scores (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "score INT NOT NULL, " +
                    "played_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void saveScore(int score) {
        String sql = "INSERT INTO scores (score) VALUES (?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, score);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public int getHighScore() {
        String sql = "SELECT MAX(score) AS max_score FROM scores";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt("max_score");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}