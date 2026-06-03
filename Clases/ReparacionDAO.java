package Clases;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ReparacionDAO{
    String insertar="INSERT INTO reparaciones (id, idVehiculo, fecha, descripcion, coste) VALUES (?,?,?,?,?);";
    String actualizar="UPDATE vehiculos SET costeAcumulado=costeAcumulado+? WHERE id=?;";
    public void registrarReparacion(Reparacion reparacion){
        try(Connection conexion =ConexionBBDD.conectar()){
                try(PreparedStatement stmt1 = conexion.prepareStatement(insertar)){
                    stmt1.setInt(1, reparacion.getIdVehiculo());
                    stmt1.setString(2, reparacion.getFecha());
                    stmt1.setString(3, reparacion.getDescripcion());
                    stmt1.setDouble(4, reparacion.getCoste());
                    stmt1.executeUpdate();
                }
                try(PreparedStatement stmt2 = conexion.prepareStatement(actualizar)){
                    stmt2.setDouble(1, reparacion.getCoste());
                    stmt2.setInt(2, reparacion.getIdVehiculo());
                    stmt2.executeUpdate();
                }
        } catch (SQLException e) {
            System.out.println("Error de conexion");
            System.out.println(e.getMessage());
        }
    }

}