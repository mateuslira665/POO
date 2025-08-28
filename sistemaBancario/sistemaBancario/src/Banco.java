import java.util.ArrayList;

public class Banco {
    private ArrayList<ContaBancaria> contas = new ArrayList<>();

    public void adicionarConta(ContaBancaria conta) {
        contas.add(conta);
    }

    public ContaBancaria buscarContaPorTitulat(String nome) {
        for (ContaBancaria conta : contas) {
            if (conta.getTitular().equalsIgnoreCase(nome)) {
                return conta;
            }

        }
        return null;
    }

    public void listarContas() {
        for (ContaBancaria conta : contas) {
            System.out.println("Conta");
        }
    }
}
