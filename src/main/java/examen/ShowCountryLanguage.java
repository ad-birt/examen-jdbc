package examen;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ShowCountryLanguage {
	public static void main(String[] args) {

		try {
			Connection miConexion=DriverManager.getConnection("jdbc:mysql://localhost:3306/world","birt","birt");
			String consulta = "select name from country c\r\n"
					+ "inner join countrylanguage cl on c.code=cl.countrycode\r\n"
					+ "where language = ?;";
			PreparedStatement prStatement=miConexion.prepareStatement(consulta);
			System.out.println("Introduce el nombre del lenguaje en inglés:");
			String lang= Consola.readString();
			prStatement.setString(1, lang);
			ResultSet miResultSet= prStatement.executeQuery();
			System.out.println("-----------------");
			while (miResultSet.next()) {
				System.out.println(miResultSet.getString(1));
			}
			prStatement.close();
			miConexion.close();
		}
		catch (Exception e) {
			System.err.println("Error de conexion");
		}
	}
}
