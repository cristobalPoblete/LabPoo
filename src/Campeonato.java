public class Campeonato {
    public static void main(String[] args) {
        CocheDeCarreras[] listaCoches = new CocheDeCarreras[4];

        listaCoches[0] = new PrototipoLM("Toyota", "GR010", 340, 1);
        listaCoches[1] = new PrototipoLM("Porsche", "963", 335, 0);
        listaCoches[2] = new GranTurismo("Ferrari", "296 GT3", 290, 30);
        listaCoches[3] = new GranTurismo("Aston Martin", "Vantage", 285, 45);

        for (int i = 0; i < listaCoches.length; i++) {
            System.out.println("--- Vehículo en posición [" + i + "] ---");
            listaCoches[i].mostrarDatos();
            listaCoches[i].competir();
            System.out.println();
        }
    }
}
