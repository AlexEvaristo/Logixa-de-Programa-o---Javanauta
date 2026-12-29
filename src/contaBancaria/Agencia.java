package contaBancaria;

public class Agencia {
    public static void main(String[] args) {
        ContaBancaria minhaConta = new ContaBancaria("Paulo Alex", 1000);

        System.out.println("O Titular da conta é: " + minhaConta.getTitular() + " Com Saldo atualizado no valor de R$" + minhaConta.getSaldo());

        minhaConta.setTitular("Paulo Alex Evaristo");
        minhaConta.setSaldo(minhaConta.getSaldo() +  500);

        String titularConta  = minhaConta.getTitular();
        double saldoFinal = minhaConta.getSaldo();

        System.out.println("O Titular da conta é: " + titularConta + " Com Saldo atualizado no valor de R$" + saldoFinal);

        ContaBancaria contaMinhaFilha = new ContaBancaria("Maria");
        System.out.println("O Titular da conta é: " + contaMinhaFilha.getTitular() + " Com Saldo atualizado no valor de R$" + contaMinhaFilha.getSaldo());


    }
}
