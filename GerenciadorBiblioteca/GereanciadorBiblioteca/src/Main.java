import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        System.out.println("---- GERENCIADOR DE BIBLIOTECA -----");
        while (true) {
            System.out.println("1. Adicionar livro");
            System.out.println("2. Listar Livros ");
            System.out.println("3. Buscar Por Títulos ");
            System.out.println("4 Sair ");
            System.out.print("Escolha uma opção: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {
                case 1:
                    System.out.print("Título ");
                    String titulo = scanner.nextLine();
                    System.out.print("Autor: ");
                    String autor = scanner.nextLine();
                    System.out.print("Ano De Publicação: ");
                    int ano = scanner.nextInt();
                    scanner.nextLine();
                    Livro livro = new Livro(titulo, autor, ano);
                    biblioteca.adicionarLivro(livro);
                    System.out.println("Livro adicionado com sucesso");
                    break;
                case 2:
                    biblioteca.listarLivros();
                    break;
                case 3:
                    System.out.print("Digite o título a buscar: ");
                    String busca = scanner.nextLine();
                    biblioteca.buscarPorTitulo(busca);
                    break;
                case 4:
                    System.out.println("Encerrando o sistema.");
                    return;
                default:
                    System.out.println("Opção inválida");
            }
            scanner.close();
        }
    }

}
