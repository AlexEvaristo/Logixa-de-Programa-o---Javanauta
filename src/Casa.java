import etapaConstrucao.PlantaCasa;

public class Casa {
    public static void main(String[] args) {
        //Criando o Objeto casa

        PlantaCasa casa = new PlantaCasa();

        //Inicializando os atributos variáveis (Caracteríscticas da casa)
        casa.numeroBanheiros = 2;
        casa.numeroQuartos = 3;
        casa.metragem = 70;
        casa.material = "Tijolo";
        casa.cor = "Cinza;";

        //Chamada da função
        casa.contruir();

        casa.pintar();

        casa.mudarCorParede("red");

        casa.alterarCaracteristica(500, 4,4, "Piso Romano");

        int resultado =   casa.somarMetragem();
        System.out.println(resultado);

        PlantaCasa casaVizinho = new PlantaCasa();

        casaVizinho.metragem = 70;
        casaVizinho.cor = "preto";
        casaVizinho.material = "Madeira";
        casaVizinho.numeroQuartos = 2;
        casaVizinho.numeroBanheiros =  1;

        casaVizinho.contruir();
        casaVizinho.pintar();
    }
}
