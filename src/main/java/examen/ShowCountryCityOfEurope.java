package examen;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ShowCountryCityOfEurope {
	public static void main(String[] args) {

		try {
			Connection miConexion=DriverManager.getConnection("jdbc:mysql://localhost:3306/world","birt","birt");
			String consulta = "SELECT name FROM country \r\n"
					+ "where continent = 'Europe'\r\n"
					+ "and name like ?";
			PreparedStatement prStatement=miConexion.prepareStatement(consulta);
			System.out.println("Introduce la letra inicial de los paises de Europa para ver sus ciudades:");
			String letter= Consola.readString();
			prStatement.setString(1, letter + "%");
			ResultSet miResultSet= prStatement.executeQuery();
		
			while (miResultSet.next()) {
				String country=miResultSet.getString(1);
				String consulta2 = "SELECT c.name, c.population from city c \r\n"
						+ "inner join country co on c.countrycode=co.code \r\n"
						+ "where co.name=?";		
				PreparedStatement prStatement2=miConexion.prepareStatement(consulta2);
				prStatement2.setString(1, country);
				ResultSet miResultSet2= prStatement2.executeQuery();
				System.out.println(country.toUpperCase());
				System.out.printf("%-30.30s  %-30.30s%n", "Ciudad", "Habitantes");
				System.out.printf("%-30.30s  %-30.30s%n", "------", "----------");	
				while (miResultSet2.next()) {
						System.out.printf("%-30.30s  %-30.30s%n", miResultSet2.getString(1), miResultSet2.getString(2));
				}
				System.out.println();
			}
			
			prStatement.close();
			miConexion.close();
		}
		catch (Exception e) {
			System.err.println("Error de conexion");
		}
	}
}
