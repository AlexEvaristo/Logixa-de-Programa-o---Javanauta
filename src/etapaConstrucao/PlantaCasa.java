package etapaConstrucao;

public class PlantaCasa implements Construcao{

    //ATRIBUTOS

    public int metragem;
    public int numeroQuartos;
    public int numeroBanheiros;
    public String cor;
    public String material;

    //Atribuindo as funções - Ordens
    @Override
    public void contruir() {
        System.out.println("A CASA foi contruída, as características são: ");

        System.out.println("Metragem " + metragem);
        System.out.println("Número de Quartos " + numeroQuartos);
        System.out.println("Número de Banheiros " + numeroBanheiros);
        System.out.println("Material " + material);
    }

    //Anotação
    @Override
    public void pintar(String cor) {
        System.out.println("\\\\\\\\\\pintando a casa com a cor : " + cor);
    }

    @Override
    public int calcularCustoContrucao(int custoPorMetro) {
        return metragem * custoPorMetro;
    }

    public void pintar() {

        System.out.println("A casa foi pintada de: " + cor);
    }

    public void mudarCorParede(String novaCor) {
        cor = novaCor;
        System.out.println("Cor Parede: " + novaCor);
        pintar();
    }

    public int somarMetragem() {
        return metragem * numeroBanheiros + numeroQuartos;
    }

    public void alterarCaracteristica(int metros, int quartos, int banheiro, String mat){
         metragem = metros;
         numeroQuartos = quartos;
         numeroBanheiros = banheiro;
         material = mat;

         contruir();
    }

}

