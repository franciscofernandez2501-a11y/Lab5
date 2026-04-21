public abstract class CocheDeCarreras {
    //Atributos
    private String marca;
    private String modelo;
    private int velocidadMaxima;

    //Constructor
    public CocheDeCarreras(String marca, String modelo, int velocidadMaxima) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidadMaxima =  velocidadMaxima;
    }

    //Metodo getMarca
    public String getMarca() {
        return marca;
    }

    //Metodo setMarca
    public void setMarca(String marca) {
        this.marca = marca;
    }

    //Metodo getModelo
    public String getModelo() {
        return modelo;
    }

    //Metodo setModelo
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    //Metodo getVelocidadMaxima
    public int getVelocidadMaxima() {
        return velocidadMaxima;
    }

    //Metodo setVelocidadMaxima
    public void setVelocidadMaxima(int velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }

    //Metodo abstracto competir
    public abstract void competir();

    //Metodo mostarDatos
    public void MostarDatos() {
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Velocidad maxima: " + getVelocidadMaxima());
    }
}