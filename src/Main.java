import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
         GranoFino g1 = new GranoFino("Trigo");
         g1.anadirMinerales("A");
         g1.anadirMinerales("B");
         GranoGruesa g2 = new GranoGruesa("Maiz");
         g2.anadirMinerales("C");
         g2.anadirMinerales("D");
         Posturas g3 = new Posturas("Alfalfa");
         g3.anadirMinerales("E");
         g3.anadirMinerales("F");
         Campos c1 = new Campos("Don jorge",80.0);
         c1.anadirMinerales("A");
         c1.anadirMinerales("B");
         Campos c2 = new Campos("Don Jorge",30.2);
         c2.anadirMinerales("E");
         c2.anadirMinerales("F");
         Campos c3 = new Campos("Don Martin",60.0);
         c3.anadirMinerales("E");
         c3.anadirMinerales("F");
         Campos c4 = new Campos("Don Satur",50.0);
         c4.anadirMinerales("C");
         c4.anadirMinerales("D");
        ArrayList<String> mineralesParaLoteEspecial =new ArrayList<>();
        mineralesParaLoteEspecial.add("E");
        mineralesParaLoteEspecial.add("F");
         //revisar campos
         g1.campoApto(c1);
         g1.campoApto(c2);
        //
         g2.campoApto(c4);
         g2.campoApto(c3);
        //
         g3.campoApto(c3);
         g3.campoApto(c2);
         //revisar granos
        c1.granoApto(g1);
        c1.granoApto(g2);
        //
        c2.granoApto(g3);
        c2.granoApto(g2);
        //
        c3.granoApto(g3);
        c3.granoApto(g2);
        //
        c4.granoApto(g2);
        c4.granoApto(g3);
         //Campo clasificable
        c2.loteEspecial(mineralesParaLoteEspecial);
        c3.loteEspecial(mineralesParaLoteEspecial);
        c4.loteEspecial(mineralesParaLoteEspecial);
    }

}