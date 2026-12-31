package associacao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Principal {
    public static void main(String[] args) {

        Carro fusca = new Carro(20);

        fusca.mostrarCilindradas();

        Funcionarios joao = new Funcionarios("João");
        Funcionarios maria = new Funcionarios("Maria");
        Funcionarios Mateus = new Funcionarios("Mateus");

        List<Funcionarios> listaFuncionarios = new ArrayList();
        listaFuncionarios.add(joao);
        listaFuncionarios.add(maria);
        listaFuncionarios.add(Mateus);

        Departamento ti = new Departamento("TI", listaFuncionarios);
        ti.mostrarFuncionarios();

        System.out.println("================================================");

        Departamento marketing = new Departamento("Marketing", Collections.emptyList());
        marketing.mostrarFuncionarios();





    }
}
