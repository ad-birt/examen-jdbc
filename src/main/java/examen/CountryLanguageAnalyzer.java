package examen;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class CountryLanguageAnalyzer {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/world";
    private static final String DB_USER = "birt";
    private static final String DB_PASSWORD = "birt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introduce el código ISO de tres letras del país: ");
        String countryCode = scanner.nextLine().toUpperCase();

        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD)) {
            int totalPopulation = getTotalPopulation(connection, countryCode);
            if (totalPopulation == 0) {
                System.out.println("País no encontrado o sin datos de población.");
                return;
            }
            displayLanguageInformation(connection, countryCode, totalPopulation);
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
        }
    }

    private static int getTotalPopulation(Connection connection, String countryCode) throws SQLException {
        String query = "SELECT Population FROM country WHERE Code = ?";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, countryCode);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("Population");
            }
        }
        return 0;
    }

    private static void displayLanguageInformation(Connection connection, String countryCode, int totalPopulation) throws SQLException {
        String query = "SELECT Language, Percentage FROM countrylanguage WHERE CountryCode = ? ORDER BY Percentage DESC";
        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setString(1, countryCode);
            ResultSet rs = stmt.executeQuery();

            System.out.printf("%-30s %-10s %-10s%n", "Idioma","Porcentaje", "Hablantes");
            while (rs.next()) {
                String language = rs.getString("Language");
     
                float percentage = rs.getFloat("Percentage");
                int speakers = (int) (totalPopulation * (percentage / 100.0));
                System.out.printf("%-30s %-10.2f %-10d%n", language, percentage, speakers);
            }
        }
    }
}
