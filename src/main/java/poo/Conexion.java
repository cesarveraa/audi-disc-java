package poo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Los datos de conexión se leen del entorno. Sin ellos se usa la base local de docker-compose.yml. */
public class Conexion {
	private static final String URL = entorno("AUDI_DB_URL", "jdbc:postgresql://localhost:5433/audi_disc");
	private static final String USER = entorno("AUDI_DB_USER", "postgres");
	private static final String PASS = entorno("AUDI_DB_PASSWORD", "solo-local");

	private static String entorno(String nombre, String local) {
		String valor = System.getenv(nombre);
		return valor == null || valor.isBlank() ? local : valor;
	}

	public Connection getConexionPostgres() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASS);
	}
}
