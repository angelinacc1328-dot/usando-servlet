package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/sweet_sugar";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    public Connection getConexion() {

        Connection con = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    URL,
                    USUARIO,
                    CLAVE
            );

            System.out.println("Conexión exitosa con la base de datos.");

        } catch (ClassNotFoundException e) {

            System.out.println(
                    "No se encontró el driver JDBC de MySQL."
            );

            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println(
                    "Error al conectar con MySQL: "
                            + e.getMessage()
            );

            e.printStackTrace();
        }

        return con;
    }
}