//Fillipe Símei Souza Ribeiro
//1261940446



public class ContaBancaria {
    String titular;
    String numeroConta;
    double saldo;

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        } else {
            System.out.println("Erro: O valor do depósito deve ser positivo.");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
        } else if (valor > this.saldo) {
            System.out.println("Erro: Saldo insuficiente para realizar o saque de R$ " + valor);
        } else {
            System.out.println("Erro: O valor do saque deve ser positivo.");
        }
    }

    public void exibirExtrato() {
        System.out.println("====== Extrato ======");
        System.out.println("Titular: " + this.titular);
        System.out.println("Conta: " + this.numeroConta);
        System.out.println(String.format("Saldo: R$ %.2f", this.saldo));
        System.out.println("=====================");
    }
}