import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Plataforma implements Subject {

    private Map<Genero, List<Observer>> inscritos = new HashMap<>();

    public Plataforma() {
        for (Genero g : Genero.values()) {
            inscritos.put(g, new ArrayList<>());
        }
    }

    @Override
    public void inscrever(Observer observer, Genero genero) {
        inscritos.get(genero).add(observer);
    }

    @Override
    public void desinscrever(Observer observer, Genero genero) {
        inscritos.get(genero).remove(observer);
    }

    @Override
    public void notificar(String titulo, Genero genero) {
        for (Observer obs : inscritos.get(genero)) {
            obs.atualizar(titulo, genero);
        }
    }

    public void adicionarConteudo(String titulo, Genero genero) {
        System.out.println("\n[PLATAFORMA] Novo conteúdo adicionado: \"" + titulo + "\" | Gênero: " + genero);
        notificar(titulo, genero);
    }
}
