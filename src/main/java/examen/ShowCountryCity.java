package examen;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ShowCountryCity {
	public static void main(String[] args) {

		try {
			Connection miConexion=DriverManager.getConnection("jdbc:mysql://localhost:3306/world","birt","birt");
			String consulta = "SELECT c.name, c.population from city c\r\n"
					+ "inner join country co on c.countrycode=co.code \r\n"
					+ "where co.name=?;";
			PreparedStatement prStatement=miConexion.prepareStatement(consulta);
			System.out.println("Introduce el nombre del país en inglés para ver sus ciudades:");
			String country= Consola.readString();
			prStatement.setString(1, country);
			ResultSet miResultSet= prStatement.executeQuery();
			System.out.printf("%-30.30s  %-30.30s%n", "Ciudad", "Habitantes");
			System.out.printf("%-30.30s  %-30.30s%n", "------", "----------");
			while (miResultSet.next()) {
				System.out.printf("%-30.30s  %-30.30s%n", miResultSet.getString(1), miResultSet.getString(2));
			}
			prStatement.close();
			miConexion.close();
		}
		catch (Exception e) {
			System.err.println("Error de conexion");
		}
	}
}
