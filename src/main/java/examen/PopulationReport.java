package examen;

import java.sql.*;
import java.util.Scanner;

public class PopulationReport {

    public static void main(String[] args) {
        // Configuración de la conexión a la base de datos
        String url = "jdbc:mysql://localhost:3306/world"; // Cambiar si la base de datos tiene otro nombre o puerto
        String username = "birt"; // Cambiar por el usuario de la base de datos
        String password = "birt"; // Cambiar por la contraseña del usuario

        Scanner scanner = new Scanner(System.in);

        System.out.print("Introduce el nombre del país: ");
        String countryName = scanner.nextLine();

        String query = """
                SELECT city.Name AS CityName, city.Population AS Population
                FROM city
                JOIN country ON city.CountryCode = country.Code
                WHERE country.Name = ?;
                """;

        try (Connection connection = DriverManager.getConnection(url, username, password);
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            // Establecer el parámetro del país
            preparedStatement.setString(1, countryName);

            // Ejecutar la consulta
            ResultSet resultSet = preparedStatement.executeQuery();

            System.out.printf("%-30s %-10s%n", "Ciudad", "Población");
            System.out.println("------------------------------------------");

            // Procesar los resultados
            boolean hasResults = false;
            while (resultSet.next()) {
                hasResults = true;
                String cityName = resultSet.getString("CityName");
                int population = resultSet.getInt("Population");
                System.out.printf("%-30s %-10d%n", cityName, population);
            }

            if (!hasResults) {
                System.out.println("No se encontraron ciudades para el país especificado.");
            }

        } catch (SQLException e) {
            System.err.println("Error al acceder a la base de datos: " + e.getMessage());
        }
    }
}
