/*
 * Exercício 03 — Lista de tarefas
 *
 * Use um ArrayList para adicionar, remover e exibir tarefas. Crie uma
 * classe Tarefa com título, data e descrição.
 */
public class Tarefa {
    private final String titulo;
    private final String data;
    private final String descricao;

    public Tarefa(String titulo, String data, String descricao) {
        this.titulo = titulo;
        this.data = data;
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return titulo + " | Data: " + data + " | Descrição: " + descricao;
    }
}
