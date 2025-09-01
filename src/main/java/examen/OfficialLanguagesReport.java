package examen;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class OfficialLanguagesReport {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce el nombre del continente para ver sus idiomas oficiales: ");
        String continent = scanner.nextLine();

        // Asegúrate de cambiar la URL, el usuario y la contraseña para tu base de datos
        String url = "jdbc:mysql://localhost:3306/world";
        String user = "birt";
        String password = "birt";

        String query = "SELECT country.Name AS CountryName, countrylanguage.Language, countrylanguage.Percentage " +
                       "FROM countrylanguage " +
                       "JOIN country ON countrylanguage.CountryCode = country.Code " +
                       "WHERE country.Continent = ? AND countrylanguage.IsOfficial = 'T' " +
                       "ORDER BY country.Name, countrylanguage.Language";

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, continent);
            ResultSet rs = pst.executeQuery();

            System.out.println(continent.toUpperCase());
            System.out.println("País" + "\t\t" + "Idioma Oficial" + "\t\t" + "% Hablantes");
            System.out.println("---------------------------------------------------------");

            while (rs.next()) {
                String countryName = rs.getString("CountryName");
                String language = rs.getString("Language");
                float percentage = rs.getFloat("Percentage");

                System.out.printf("%-15s %-25s %5.1f%%\n", countryName, language, percentage);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

