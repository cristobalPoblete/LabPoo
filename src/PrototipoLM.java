public class PrototipoLM extends CocheDeCarreras {
    private int sistemaHibrido;

    public PrototipoLM(String marca, String modelo, int velocidadMaxima, int sistemaHibrido) {
        super(marca, modelo, velocidadMaxima);
        this.sistemaHibrido = sistemaHibrido;
    }

    public int getSistemaHibrido() {
        return sistemaHibrido;
    }

    public void setSistemaHibrido(int sistemaHibrido) {
        this.sistemaHibrido = sistemaHibrido;
    }

    @Override
    public void competir() {
        if (sistemaHibrido == 1) {
            System.out.println("El PrototipoLM está compitiendo con un motor híbrido activado.");
        } else {
            System.out.println("El PrototipoLM está compitiendo utilizando únicamente su motor de combustión.");
        }
    }
}
