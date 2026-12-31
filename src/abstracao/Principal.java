package abstracao;

public class Principal {
    public static void main(String[] args) {
        Funcionario joao = new Funcionario("Rua das Flores", "Nova Serrana",
                "306", "MG", "355200-84", "Paulo Alex Evaristo",
                "03433223661", "Programador JAVA");

        Cliente joana = new Cliente("Rua das Rosas", "Rio de Janeiro",
                "RJ", "021120120223", "Joana Almeida", "03100220332");

        System.out.println(joao);
        joao.mostarEndereco();
        System.out.println(joana);
        joana.mostarEndereco();
    }
}
