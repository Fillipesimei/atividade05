//Fillipe Símei Souza Ribeiro
//1261940446



public class TesteContaBancaria {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "Fillipe Símei";
        conta.numeroConta = "0079-7";
        conta.saldo = 0; 

        conta.depositar(750.00);
        conta.depositar(400.00);
        conta.sacar(300.00);
        
        conta.exibirExtrato();
    }
}