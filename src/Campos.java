import java.util.ArrayList;

public class Campos {
    String nombre;
    ArrayList<String>Minerales;
    Double hectareas;

    public Campos(String nombre, Double hectareas) {
        this.nombre = nombre;
        Minerales = new ArrayList<>();
        this.hectareas = hectareas;
    }
    public void anadirMinerales(String mineral){
        Minerales.add(mineral);
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<String> getMinerales() {
        return Minerales;
    }

    public void setMinerales(ArrayList<String> minerales) {
        Minerales = minerales;
    }

    public Double getHectareas() {
        return hectareas;
    }

    public void setHectareas(Double hectareas) {
        this.hectareas = hectareas;
    }
    public void granoApto (Granos granoArevisar){
        ArrayList <String> mineralesGranoArevisar = granoArevisar.getMinerales();
        int mineralesCompatibles = 0;
        for (int i = 0; i<Minerales.size(); i++){
            for (int j = 0; j<mineralesGranoArevisar.size(); j++){
                if (Minerales.get(i).equals(mineralesGranoArevisar.get(j))){
                    mineralesCompatibles++;
                }
            }
        }
        if (Minerales.size()==mineralesCompatibles){
            System.out.println("El campoes apto para platar: "+nombre);
        }else {
            System.out.println("El campo: no es apto para platar: "+nombre);
        }
    }

    public void loteEspecial (ArrayList<String>mineralesEspeciales){
    int contador = 0;
    for (int i = 0; i<mineralesEspeciales.size();i++){
        for (int j = 0;  j<Minerales.size();j++){
            if (mineralesEspeciales.get(i).equals(Minerales.get(j))) {
            contador++;
            }
            }
        }
        if(contador==mineralesEspeciales.size()){
            System.out.println("El campo es un lote especial");
        }else {
            System.out.println("El campo no es un lote especial");
        }
    }
    }



