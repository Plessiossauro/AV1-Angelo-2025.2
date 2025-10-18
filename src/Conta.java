public class Conta {

    private long numero;
    private int agencia;
    private double saldo;

    public Conta(long numero, int agencia) {
        this.numero = numero;
        this.agencia = agencia;
    }

    public boolean sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public void depositar(double valor){
        if(valor > 0){
            saldo+= valor;
        }
    }

    public boolean transferir(double valor, Conta contaDestino) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            contaDestino.depositar(valor);
            return true;
        }
        return false;
    }

    public double getSaldo() {
        return saldo;
    }

    public long getNumero() {
        return numero;
    }

    public int getAgencia() {
        return agencia;
    }


}