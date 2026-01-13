package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexion {
    // Cambia el URL para apuntar a tu instancia EC2, usa la estructura:
    // jdbc:mysql://<ec2-public-ip>:3306/nombre_base_datos

    private static final String URL = "jdbc:mysql://<ec2-public-ip>:3306/konecta";
    private static final String USER = "root";           // Usuario de la base de datos en EC2
    private static final String PASS = "";       // Contraseña de la base de datos en EC2

    public static Connection conectar() {
        Connection con = null;
        try {
            // Driver para MySQL moderno:
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("✅ Conexión exitosa a la base de datos.");
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("❌ Error al conectar: " + e.getMessage());
        }
        return con;
    }
}
