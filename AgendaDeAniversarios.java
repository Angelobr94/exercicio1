package exercicio1;

public interface AgendaDeAniversarios {
    void adicionarAniversariante(Aniversariante a);
    void removerAniversariante(Aniversariante a);
    Aniversariante buscarAniversariante(String nome);
    void listarAniversariantes();
}
