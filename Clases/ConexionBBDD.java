package Clases;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBBDD{
    private static final String url="jdbc:sqlite:taller.db";
    public static Connection conectar()throws SQLException{
        return DriverManager.getConnection(url);
    }

}