package Main;
import java.util.ArrayList;
import Clases.*;
public class ProgramaPrincipal{
    public static void main (String[]args){
        Vehiculo vehiculo=new Vehiculo("1234-ABC","Toyota", 50000, 0.0);
        VehiculosDAO vdao=new VehiculosDAO();
        vdao.insertarVehiculos(vehiculo);
        ArrayList<Vehiculo>vehiculos=vdao.listarVehiculos();
        for(Vehiculo v : vehiculos){
            System.out.println(v.toString());
        }
        Reparacion reparacion = new Reparacion(1, "2024-05-20", "Cambio de pastillas", 250.50);
        ReparacionDAO rdao = new ReparacionDAO();
        rdao.registrarReparacion(reparacion);

        vehiculos=vdao.listarVehiculos();
        for(Vehiculo v : vehiculos){
            System.out.println(v.toString());
        }

        
    }
}