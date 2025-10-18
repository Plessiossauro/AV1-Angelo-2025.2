import java.util.ArrayList;
import java.util.List;

public class Cliente {

    private String nome;
    private String CPF;

    private List<Conta> contas = new ArrayList<>();

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.CPF = CPF;
    }

    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }

    public String getNome() {
        return nome;
    }
}