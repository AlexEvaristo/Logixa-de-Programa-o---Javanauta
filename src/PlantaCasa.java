public class PlantaCasa {

    //ATRIBUTOS

    int metragem;
    int numeroQuartos;
    int numeroBanheiros;
    String cor;
    String mateiral;

    //Atribuindo as funções - Ordens
    public void contruir() {
        System.out.println("A CASA foi contruída, as características são: ");

        System.out.println("Metragem " + metragem);
        System.out.println("Número de Quartos " + numeroQuartos);
        System.out.println("Número de Banheiros " + numeroBanheiros);
        System.out.println("Material " + mateiral);
    }

    public void pintar() {
        System.out.println("A casa foi pintada de: " + cor);
    }


}

