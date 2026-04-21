public class GranTurismo extends CocheDeCarreras {
    private int pesoExtraLastre;

    public GranTurismo(String marca, String modelo, int velocidadMaxima, int pesoExtraLastre) {
        super(marca, modelo, velocidadMaxima);
        this.pesoExtraLastre = pesoExtraLastre;
    }

    public int getPesoExtraLastre() {
        return pesoExtraLastre;
    }

    public void setPesoExtraLastre(int pesoExtraLastre) {
        this.pesoExtraLastre = pesoExtraLastre;
    }

    @Override
    public void competir() {
        if (pesoExtraLastre >= 100){
            System.out.println("El conductor no pudo maniobrar bien");
        } else {
            System.out.println("El conductor pudo manejar bien");
        }
    }
}
