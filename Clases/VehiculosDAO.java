package Clases;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class VehiculosDAO{
    String listar="SELECT id, matricula, marca, kilometros, costeAcumulado FROM vehiculos;";
    String insertar="INSERT INTO vehiculos( matricula, marca, kilometros)VALUES(?,?,?);";
    String eliminar="DELETE FROM vehiculos WHERE id=?;";

    public ArrayList<Vehiculo>listarVehiculos(){
        ArrayList<Vehiculo> lista = new ArrayList<>();
        try(Connection conexion=ConexionBBDD.conectar();
           PreparedStatement stmt =conexion.prepareStatement(listar);
        ResultSet rs =stmt.executeQuery() ) {
                while (rs.next()) {
                    Vehiculo vehiculo =new Vehiculo(
                        rs.getInt("id"),
                        rs.getString("matricula"),
                        rs.getString("marca"),
                        rs.getDouble("kilometros"),
                        rs.getDouble("costeAcumulado")
                    );
                    lista.add(vehiculo);
                }
            
        } catch (SQLException e) {
            System.out.println("Error de conexion");
            System.out.println(e.getMessage());
        }
        return lista;
    }
    public void insertarVehiculos(Vehiculo vehiculo){
            try(Connection conexion=ConexionBBDD.conectar();
                PreparedStatement stmt =conexion.prepareStatement(insertar)) {
                    stmt.setString(2, vehiculo.getMatricula());
                    stmt.setString(3, vehiculo.getMarca());
                    stmt.setDouble(4, vehiculo.getKilometros());
                    int filasInsertadas=stmt.executeUpdate();
                    System.out.println("Filas insertadas: " +filasInsertadas);
                
            } catch (SQLException e) {
                System.out.println("Error de conexion");
                System.out.println(e.getMessage());
            }
    }
    public void eliminarVehiculos(int id){
        try(Connection conexion=ConexionBBDD.conectar();
        PreparedStatement stmt =conexion.prepareStatement(eliminar)) {
            stmt.setInt(1, id);
            int filasEliminadas=stmt.executeUpdate();
            System.out.println("Filas eliminadas: " +filasEliminadas);
        } catch (SQLException e) {
            System.out.println("Error de conexion");
            System.out.println(e.getMessage());
        }
    }
}