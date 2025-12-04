package com.student.portfolio;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;

import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final String DB_URL = "jdbc:sqlite:database/portfolio.db";

    public static void main(String[] args) {
        System.out.println("🚀 Starting Portfolio Manager...");

        List<Asset> assets = loadAssetsFromCSV("src/main/resources/data.csv");

        saveToDatabase(assets);
        runPythonOptimizer();
    }

    private static List<Asset> loadAssetsFromCSV(String filePath) {
        List<Asset> assets = new ArrayList<>();
        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            List<String[]> rows = reader.readAll();
            // Skip header row if present
            for (int i = 1; i < rows.size(); i++) {
                String[] row = rows.get(i);
                String ticker = row[0];
                double price = Double.parseDouble(row[1]);
                double returnRate = Double.parseDouble(row[2]);
                double risk = Double.parseDouble(row[3]);

                assets.add(new Asset(ticker, price, returnRate, risk));
            }
            System.out.println("Loaded " + assets.size() + " assets from CSV.");
        } catch (IOException | CsvException e) {
            System.err.println("Error reading CSV: " + e.getMessage());
        }
        return assets;
    }

    private static void saveToDatabase(List<Asset> assets) {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            if (conn != null) {
                // Create Table
                Statement stmt = conn.createStatement();
                String sql = "CREATE TABLE IF NOT EXISTS assets (" +
                             "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                             "ticker TEXT NOT NULL," +
                             "price REAL," +
                             "expected_return REAL," +
                             "risk REAL)";
                stmt.execute(sql);
                stmt.execute("DELETE FROM assets");

                // Insert new data
                String insertSql = "INSERT INTO assets(ticker, price, expected_return, risk) VALUES(?,?,?,?)";
                PreparedStatement pstmt = conn.prepareStatement(insertSql);

                for (Asset asset : assets) {
                    pstmt.setString(1, asset.getTicker());
                    pstmt.setDouble(2, asset.getCurrentPrice());
                    pstmt.setDouble(3, asset.getExpectedReturn());
                    pstmt.setDouble(4, asset.getRisk());
                    pstmt.executeUpdate();
                }
                System.out.println("Saved assets to SQLite database.");
            }
        } catch (SQLException e) {
            System.err.println("Database Error: " + e.getMessage());
        }
    }

    private static void runPythonOptimizer() {
        System.out.println("Launching Python Optimizer...");
        try {
            // This command runs the python script
            ProcessBuilder pb = new ProcessBuilder("python3", "scripts/optimize.py");
            pb.inheritIO(); // Show python output in Java console
            Process process = pb.start();
            process.waitFor();
            System.out.println("Python Optimization Complete.");
        } catch (IOException | InterruptedException e) {
            System.err.println("Failed to run Python script: " + e.getMessage());
        }
    }
}