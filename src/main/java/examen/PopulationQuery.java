package examen;

import java.sql.*;
import java.util.Scanner;

public class PopulationQuery {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter population: ");
        int population = sc.nextInt();

        String url = "jdbc:mysql://localhost:3306/world?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC";
        String username = "birt";
        String password = "birt";

        try (Connection con = DriverManager.getConnection(url, username, password);
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT Name,Population FROM country WHERE Population > " + population)) {
            while (rs.next()) {
                String name = rs.getString("Name");
                int pop = rs.getInt("Population");
                System.out.println(name + " - " + pop);
            }
            sc.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
