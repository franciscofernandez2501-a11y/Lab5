import java.util.ArrayList;
public class Campeonato {
    public static void main(String[] args) {

        //Declaracion de arrayList
        ArrayList<CocheDeCarreras> listaCoches = new ArrayList<>();

        //Declaracion de objetos
        CocheDeCarreras prototipo1 = new PrototipoLM(true, "Chevrolet", "Matonaje", 80000);
        CocheDeCarreras prototipo2 = new PrototipoLM(false, "Nissan", "Ladronaje", 60000);
        CocheDeCarreras granTurismo1 = new GranTurismo(12, "Ferrari", "F40", 40000);
        CocheDeCarreras granTurismo2 = new GranTurismo(14, "Lamborghini", "F150", 20000);

        //Añadir contenido al arrayList
        listaCoches.add(prototipo1);
        listaCoches.add(prototipo2);
        listaCoches.add(granTurismo1);
        listaCoches.add(granTurismo2);

        //Recorrer el arrayList
        for (CocheDeCarreras coche : listaCoches) {
            coche.MostarDatos();
            coche.competir();
            System.out.println();
        }
    }
}