import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Hotel hotel = new Hotel(10);
        int opcao;

        do {
            System.out.println("=======  GERENCIADOR DE HOTEL =====");
            System.out.println(" 1 - Resevar Quarto: ");
            System.out.println("2 - Liberar Quarto: ");
            System.out.println("3 - Listar Quartos: ");
            System.out.println("0 - Sair: ");
            System.out.println("Escolha uma opção: ");
            opcao = scanner.nextInt();
        
            switch (opcao) {
                case 1:
                System.out.print("Número do quarto para resevar: ");
                int numeroResevar = scanner.nextInt();
                hotel.resevar(numeroResevar);
                break;

                case 2:
                System.out.print("Número do quarto para liberar: ");
                int numeroLiberar = scanner.nextInt();
                hotel.liberar(numeroLiberar);
                break;

                case 3:
                hotel.listarQuartos();
                break;

                case 0:
                System.out.println("Encerrando o sistema...");
                break;
                default:
                System.out.println("Opção Inválida, Tente Novamente.");
            } 
        } while(opcao != 0);
        scanner.close();
    }

}
