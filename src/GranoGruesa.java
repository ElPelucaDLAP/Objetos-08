import java.util.ArrayList;

public class GranoGruesa extends Granos {

    public GranoGruesa (String nombre){
        this.nombre=nombre;
        this.minerales = new ArrayList<>();
    }

    @Override
    public void anadirMinerales(String mineral) {
        super.anadirMinerales(mineral);
    }

    @Override
    public void campoApto(Campos campo) {
        super.campoApto(campo);
    }
}
