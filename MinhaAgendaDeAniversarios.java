package exercicio1;

import java.util.ArrayList;

public class MinhaAgendaDeAniversarios implements AgendaDeAniversarios {

    private ArrayList<Aniversariante> listaAniversariantes;

    public MinhaAgendaDeAniversarios() {
        listaAniversariante = new ArrayList<>();
    }

    @Override
    public void adicionarAniversariante(Aniversariante a) {
        listaAniversariante.add(a);
    }

    @Override
    public void removerAniversariante(Aniversariante a) {
        listaAniversariante.remove(a);
    }

    @Override
    public Aniversariante buscarAniversariante(String nome) {
        for (Aniversariante a : listaAniversariante) {
            if (a.getNome().equalsIgnoreCase(nome)) {
                return a;
            }
        }
        return null;
    }

    @Override
    public void listarAniversariantes() {
        for (Aniversariante a : listaAniversariante) {
            System.out.println(a);
        }
    }
}
