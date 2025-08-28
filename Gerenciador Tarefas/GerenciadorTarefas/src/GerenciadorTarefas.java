import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GerenciadorTarefas {
    private List <Tarefa> tarefas = new ArrayList<>();

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public void listarTarefas() {
        tarefas.stream().sorted(Comparator.comparingInt(Tarefa::getPrioridade)).forEach(System.out::println);
    }

    public void concluirTarefas(String descricao) {
        for(Tarefa tarefa : tarefas) {
            if(tarefa.getDescricao().equalsIgnoreCase(descricao)) {
                tarefa.concluir();
                System.out.println("Tarefa Conluída com Sucesso. ");
                return;
            }
        }
        System.out.println("Tarefa Não encotrada. " );
    }

}
