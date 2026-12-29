package contaBancaria;

public class ContaBancaria {
    //Atributos Privados

    private String titular;
    private double saldo;

    //Getter e Setter - Métodos Padrões para acessar e modificar os atributos.

    // Get - Médoto para Obter o titular
    public String getTitular() {
        return titular;
    }

    // Set - Método para Modificar o Titular
    public void setTitular(String titular) {
        //Palavra-chave, muito utilizada para se referir ao atributo.
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    //CONSTRUTOR - Com Atributos - Atributos inseridos dentro do paramentro.
    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    //CONSTRUTOR SEM ATRIBUTOS
    public ContaBancaria() {
    }

    //CONSTRUTOE que inicializa a cobta bancaria com saldo 0
    public ContaBancaria(String titular) {
        this.titular = titular;
        this.saldo = 0;
    }
}
