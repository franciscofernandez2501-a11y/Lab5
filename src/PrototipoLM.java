public class PrototipoLM extends CocheDeCarreras {
    //Atributos
    private boolean sistemaHibrido;

    //Constructor
    public PrototipoLM(boolean sistemaHibrido, String marca, String modelo, int velocidadMaxima) {
        super(marca, modelo, velocidadMaxima);
        this.sistemaHibrido = sistemaHibrido;
    }

    //Metodo competir (sobrescrito)
    @Override
    public void competir() {
        if (this.sistemaHibrido) {
            System.out.println("Compitiendo a maxima potencia usando el motor hibrido y el de combustion");
        } else {
            System.out.println("Compitiendo utilizando unicamente el motor de combustion tradicional");
        }
    }
}