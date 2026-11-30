package org.example;

import java.math.BigDecimal;
import java.sql.*;

public class Main {

    static final String URL = "jdbc:postgresql://localhost:5432/charity.db";
    static final String USER = "postgres";
    static final String PASSWORD = "admin";

    public static void main(String[] args) throws Exception {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            clearTables(conn);
            seedCategories(conn);
            seedExpenditures(conn);
            printExpenditures(conn);
        }
    }

    static void clearTables(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.executeUpdate("TRUNCATE expenditure, expenditure_category");
        }
        System.out.println("Tables cleared.");
    }

    static void seedCategories(Connection conn) throws SQLException {
        String sql = "INSERT INTO expenditure_category (id, name) VALUES (?, ?)";
        Object[][] data = {
                {1, "Logistics"}, {2, "Salaries"}, {3, "Kitchen Supplies"},
                {4, "Utilities"}, {5, "Maintenance"}
        };
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (Object[] row : data) {
                ps.setInt(1, (Integer) row[0]);
                ps.setString(2, (String) row[1]);
                ps.addBatch();
            }
            int[] result = ps.executeBatch();
            System.out.println("Inserted " + result.length + " categories.");
        }
    }

    static void seedExpenditures(Connection conn) throws SQLException {
        String sql = "INSERT INTO expenditure (id, amount, reason, category_id) VALUES (?, ?, ?, ?)";
        Object[][] data = {
                {1, "1500.00",  "Truck fuel for delivery",           1},
                {2, "800.00",   "Van rental for food distribution",  1},
                {3, "12000.00", "Monthly kitchen staff salaries",    2},
                {4, "3500.50",  "Rice and cooking oil purchase",     3},
                {5, "1200.00",  "Gas cylinders for kitchen",         3},
                {6, "650.75",   "Electricity bill",                  4},
                {7, "300.00",   "Water bill",                        4},
                {8, "950.00",   "Oven repair",                       5}
        };
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (Object[] row : data) {
                ps.setInt(1, (Integer) row[0]);
                ps.setBigDecimal(2, new BigDecimal((String) row[1]));
                ps.setString(3, (String) row[2]);
                ps.setInt(4, (Integer) row[3]);
                ps.addBatch();
            }
            int[] result = ps.executeBatch();
            System.out.println("Inserted " + result.length + " expenditures.");
        }
    }

    static void printExpenditures(Connection conn) throws SQLException {
        String sql = """
            SELECT e.id, e.amount, e.reason, c.name AS category
            FROM expenditure e
            JOIN expenditure_category c ON c.id = e.category_id
            ORDER BY e.id
            """;
        System.out.println("\nID | AMOUNT | REASON | CATEGORY");
        System.out.println("----------------------------------------");
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | "
                        + rs.getBigDecimal("amount") + " | "
                        + rs.getString("reason") + " | "
                        + rs.getString("category"));
            }
        }
    }
}
