public class ContaCorrente extends Conta implements Tributavel {

    public ContaCorrente( long numero, int agencia) {
        super(numero, agencia);
    }

    @Override
    public boolean sacar(double valor) {
        double taxaFixa = 5.00;
        return super.sacar(valor + taxaFixa);
    }

    @Override
    public double calcularImposto() {
        return this.getSaldo() * 0.01;
    }
}