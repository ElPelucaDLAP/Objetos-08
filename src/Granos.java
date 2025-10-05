import java.util.ArrayList;

public class Granos {
    String nombre;
    ArrayList<String> minerales;

    public ArrayList<String> getMinerales() {
        return minerales;
    }

    public void setMinerales(ArrayList<String> minerales) {
        this.minerales = minerales;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void anadirMinerales(String mineral){
        minerales.add(mineral);
    }
    public void campoApto (Campos campo){
        ArrayList <String> mineralesCampoArevisar = campo.getMinerales();
        int mineralesCompatibles = 0;
        for (int i = 0; i<minerales.size(); i++){
            for (int j = 0; j<mineralesCampoArevisar.size(); j++){
                if (minerales.get(i).equals(mineralesCampoArevisar.get(j))){
                    mineralesCompatibles++;
                }
            }
        }
        if (minerales.size()==mineralesCompatibles){
            System.out.println("El campo es apto para platar: "+nombre);
        }else {
            System.out.println("El campo no es apto para platar: "+nombre);
        }
    }
    }

