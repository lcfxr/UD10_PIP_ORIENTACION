package Clases;
public class Vehiculo{
    int id;
    String matricula;
    String marca;
    double kilometros;
    double costeAcumulado;

    public Vehiculo(int id, String matricula, String marca, double kilometros, double costeAcumulado){
        this.id=id;
        this.matricula=matricula;
        this.marca=marca;
        this.kilometros=kilometros;
        this.costeAcumulado=costeAcumulado;
    }
    public Vehiculo( String matricula, String marca, double kilometros, double costeAcumulado){
        this.matricula=matricula;
        this.marca=marca;
        this.kilometros=kilometros;
        this.costeAcumulado=costeAcumulado;
    }
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id=id;
    }
    public String getMatricula(){
        return matricula;
    }
    public void setMatricula(String matricula){
        this.matricula=matricula;
    }
    public String getMarca(){
        return marca;
    }
    public void setMarca(String marca){
        this.marca=marca;
    }
    public double getKilometros(){
        return kilometros;
    }
    public void setKilometros(double kilometros){
        this.kilometros=kilometros;
    }
    public double getCosteAcumulado(){
        return costeAcumulado;
    }
    public void setCosteAcumulado(double costeAcumulado){
        this.costeAcumulado=costeAcumulado;
    }
    @Override
    public String toString(){
        return getId()+ " - " +getMatricula()+ " - " +getMarca()+ " - " +getKilometros()+ " - " +getCosteAcumulado();
    }
}