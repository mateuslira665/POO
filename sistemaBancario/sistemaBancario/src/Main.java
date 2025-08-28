import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("--- MENU BANCO ---");
            System.out.println("1. Criar nova conta");
            System.out.println("2. Depositar");
            System.out.println("3. Sacar");
            System.out.println("4. Ver contas ");
            System.out.println("5. Sair");
            System.out.print("Escolha uma Opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Nome do titular: ");
                String nome = scanner.nextLine();
                banco.adicionarConta(new ContaBancaria(nome));
                System.out.println("Conta criada com sucesso");
            } else if (opcao == 2) {
                System.out.print("Nome do titular");
                String nome = scanner.nextLine();
                ContaBancaria conta = banco.buscarContaPorTitulat(nome);
                if (conta != null) {
                    System.out.print("Valor a Depositar");
                    double valor = scanner.nextDouble();
                    conta.depositar(valor);
                } else {
                    System.out.println("Conta não Encotrada.");
                }
            } else if (opcao == 3) {
                System.out.print("Nome do titular");
                String nome = scanner.nextLine();
                ContaBancaria conta = banco.buscarContaPorTitulat(nome);
                if (conta != null) {
                    System.out.print("Valor a sacar");
                    double valor = scanner.nextDouble();
                    conta.sacar(valor);
                } else {
                    System.out.println("Conta não encontrada.");
                }
            } else if (opcao == 4) {
                banco.listarContas();
            } else if (opcao == 5) {
                System.out.println("Enecerrando progama...  ");
                break;
            }

            scanner.nextLine();

        }
        scanner.close();

    }

}
