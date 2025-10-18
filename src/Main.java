public class Main {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Jailson Mendes", "495283645");

        ContaCorrente contaCorrente = new ContaCorrente(63564, 1);
        ContaPoupanca contaPoupanca = new ContaPoupanca(3543, 1);

        cliente.adicionarConta(contaCorrente);
        cliente.adicionarConta(contaPoupanca);

        System.out.println("Saldo inicial da conta corrente: R$" + contaCorrente.getSaldo());
        System.out.println("Saldo inicial da conta poupança: R$" + contaPoupanca.getSaldo());

        contaCorrente.depositar(2050);
        contaPoupanca.depositar(500);

        System.out.println("\nSaldo da conta corrente após deposito de R$2050,00: R$" + contaCorrente.getSaldo());
        System.out.println("Saldo da conta poupança após deposito de R$500,00: R$" + contaPoupanca.getSaldo());

        contaCorrente.sacar(20);
        System.out.println("\nSaldo da Conta Corrente após sacar R$20,00 + taxa fixa de R$5,00 aplicada: R$" + contaCorrente.getSaldo());

        contaPoupanca.transferir(10, contaCorrente);
        System.out.println("\nTransferencia de R$10.00 para a Conta de Poupança -> Conta Corrente");
        System.out.println("Saldo da Conta Corrente: R$" + contaCorrente.getSaldo());
        System.out.println("Saldo da Conta de Poupança: R$" + contaPoupanca.getSaldo());


        Impostometro calculo = new Impostometro();
        double imposto = calculo.calcularImposto(contaCorrente);
        System.out.println("\nCalculo do imposto ao saldo atual da Conta Corrente R$" + contaCorrente.getSaldo() + ": R$" + imposto);
    }
}