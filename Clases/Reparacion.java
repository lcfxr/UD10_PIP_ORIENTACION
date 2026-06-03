package Clases;
public class Reparacion {

    int id;
    int idVehiculo;
    String fecha;
    String descripcion;
    double coste;

    public Reparacion(int id, int idVehiculo, String fecha, String descripcion, double coste){
        this.id=id;
        this.idVehiculo=idVehiculo;
        this.fecha=fecha;
        this.descripcion=descripcion;
        this.coste=coste;
    }
    public Reparacion( int idVehiculo, String fecha, String descripcion, double coste){
        this.idVehiculo=idVehiculo;
        this.fecha=fecha;
        this.descripcion=descripcion;
        this.coste=coste;
    }

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id=id;
    }
    public int getIdVehiculo(){
        return idVehiculo;
    }
    public void setIdVehiculo(int idVehiculo){
        this.idVehiculo=idVehiculo;
    }
    public String getFecha(){
        return fecha;
    }
    public void setFecha(String fecha){
        this.fecha=fecha;
    }
    public String getDescripcion(){
        return descripcion;
    }
    public void setDescripcion(String descripcion){
        this.descripcion=descripcion;
    }
    public double getCoste(){
        return coste;
    }
    public void setCoste(double coste){
        this.coste=coste;
    }
    @Override
    public String toString(){
        return getId()+ " - " +getIdVehiculo()+ " - " +getFecha()+ " - " +getDescripcion()+ " - " +getCoste();
    }
}
