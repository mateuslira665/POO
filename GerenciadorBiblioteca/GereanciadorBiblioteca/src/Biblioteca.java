import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Livro> livros;
    public Biblioteca() {
        livros = new ArrayList<>();
    }
    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }
    public void listarLivros() {
        if (livros.isEmpty()) {
            System.out.println("Nemhum livro cadastrado");
        } else {
            for (Livro livro : livros) {
                System.out.println("-----------");
                livro.exibirInformacoes();
            }
        }
    }
    public void buscarPorTitulo(String titulo) {
        boolean encontrado = false;
        for (Livro livro : livros) {
            if (livro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                System.out.println("----------");
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("Nemhum livro encontrado com esse t");
        }
    }
}
