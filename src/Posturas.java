import java.util.ArrayList;

public class Posturas extends Granos{
    double hectareasMinimas;
    public Posturas (String nombre){
       this.nombre=nombre;
       this.minerales = new ArrayList<>();
       this.hectareasMinimas = 50;
    }

    public double getHectareasMinimas() {
        return hectareasMinimas;
    }

    public void setHectareasMinimas(double hectareasMinimas) {
        this.hectareasMinimas = hectareasMinimas;
    }

    @Override
    public void anadirMinerales(String mineral) {
        super.anadirMinerales(mineral);
    }

    @Override
    public void campoApto(Campos campo) {
        if (campo.getHectareas()>=hectareasMinimas){
            super.campoApto(campo);
        }else {
            System.out.println("No es apto para plantar");
        }
    }
}
