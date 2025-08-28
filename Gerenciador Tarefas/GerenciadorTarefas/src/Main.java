import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorTarefas gerenciador = new GerenciadorTarefas();

        while (true) {
            System.out.println("--- MENU TAREFAS ---");
            System.out.println("1 - Adicionar tarefa: ");
            System.out.println("2 - Listar Tarefas: ");
            System.out.println("2 - Conluir Tarefa: ");            
            System.out.println("0 - Sair");
            int opcao = scanner.nextInt();
            scanner.nextLine();
            switch(opcao) {
                case 1:
                System.out.print("Descrição da tarefa: ");
                String desc = scanner.nextLine();
                System.out.print("Prioridade (1 - Alta, 2 - Média, 3 - Baixa)");
                int prioridade = scanner.nextInt();
                scanner.nextLine();
                gerenciador.adicionarTarefa(new Tarefa(desc, prioridade));

                case 2:
                gerenciador.listarTarefas();
                break;

                case 3:
                System.out.println("Descrição da tarefa a concluir:  ");
                String concluir = scanner.nextLine();
                gerenciador.concluirTarefas(concluir);

                case 0:
                System.out.println("Encerrando...");
                return;

                default:
                System.out.println("Opção Inválida");
            }
            scanner.close();

        }
    } 

}
