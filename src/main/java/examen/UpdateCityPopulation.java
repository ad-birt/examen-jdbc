package examen;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateCityPopulation {

	public static void main(String[] args) {
		
		try {
			Connection miConexion=DriverManager.getConnection("jdbc:mysql://localhost:3306/world","birt","birt");
			String consulta = "Update city c inner join country co on co.code=c.countrycode set c.name = upper(c.name) where c.population > 1000000 and co.continent =?;";
			PreparedStatement prStatement=miConexion.prepareStatement(consulta);
			System.out.println("Introduce el nombre del continente para actualizar sus ciudades grandes a mayúscula:");
			String codCont = Consola.readString();
			prStatement.setString(1, codCont);
			int resultado = prStatement.executeUpdate();//devuelve el número de filas que ha modificado el DML
			if (resultado>=1) { 
				
					System.out.println("Se han modificado correctamente "+resultado+" ciudades");
			}
			else {
				System.out.println("El continente introducido no es correcto");
			}
			prStatement.close(); //liberamos recursos
			miConexion.close();
		}
		catch (Exception e) {
			System.err.println("Error de conexion");
		}
	}

}
