import etapaConstrucao.PlantaCasa;

public class Casa {
    public static void main(String[] args) {
        //Criando o Objeto casa

        PlantaCasa casa = new PlantaCasa();

        //Inicializando os atributos variáveis (Caracteríscticas da casa)
        casa.numeroBanheiros = 2;
        casa.numeroQuartos = 3;
        casa.metragem = 70;
        casa.mateiral = "Tijolo";
        casa.cor = "Cinza;";

        //Chamada da função
        casa.contruir();

        casa.pintar();

        int resultado =   casa.somarMetragem();
        System.out.println(resultado);

    }
}
