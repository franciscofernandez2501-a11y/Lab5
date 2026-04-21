public class GranTurismo extends CocheDeCarreras {
    //Atributos
    private int pesoExtraLastre;

    //Constructor
    public GranTurismo(int pesoExtraLastre, String marca, String modelo, int velocidadMaxima) {
        super(marca, modelo, velocidadMaxima);
        this.pesoExtraLastre = pesoExtraLastre;
    }

    //Metodo competir (sobrescrito)
    @Override
    public void competir() {
        System.out.println("El piloto esta gestionando la conduccion soportando un lastre extra de " + this.pesoExtraLastre);
    }
}