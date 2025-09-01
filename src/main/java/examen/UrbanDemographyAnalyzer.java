package examen;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class UrbanDemographyAnalyzer {

    public static void main(String[] args) {
        // Utilizar try-with-resources para asegurar que el Scanner se cierra
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Introduce el código de país ISO para ver su demografía urbana: ");
            String countryCode = scanner.nextLine().toUpperCase();

            // Asegúrate de cambiar la URL, el usuario y la contraseña para tu base de datos
            String url = "jdbc:mysql://localhost:3306/world";
            String user = "birt";
            String password = "birt";

            String countryPopulationQuery = "SELECT Population FROM country WHERE Code = ?";
            String cityQuery = "SELECT Name, Population FROM city WHERE CountryCode = ? ORDER BY Population DESC";

            // try-with-resources para asegurar que todos los recursos se cierran
            try (Connection con = DriverManager.getConnection(url, user, password);
                 PreparedStatement pstCountry = con.prepareStatement(countryPopulationQuery);
                 PreparedStatement pstCity = con.prepareStatement(cityQuery)) {

                pstCountry.setString(1, countryCode);
                ResultSet rsCountry = pstCountry.executeQuery();

                if (rsCountry.next()) {
                    int totalPopulation = rsCountry.getInt("Population");

                    pstCity.setString(1, countryCode);
                    ResultSet rsCity = pstCity.executeQuery();

                    System.out.println("Análisis de Demografía Urbana");
                    System.out.println("Ciudad" + "\t\t" + "Población" + "\t\t" + "% del Total Nacional");
                    System.out.println("---------------------------------------------------------");

                    while (rsCity.next()) {
                        String cityName = rsCity.getString("Name");
                        int cityPopulation = rsCity.getInt("Population");
                        double percentage = (double) cityPopulation / totalPopulation * 100;

                        System.out.printf("%-15s %-15d %5.2f%%\n", cityName, cityPopulation, percentage);
                    }
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


