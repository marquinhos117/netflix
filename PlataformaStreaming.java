package observer;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * ============================================================
 * CONCRETE SUBJECT — PlataformaStreaming
 * ============================================================
 * Implementação concreta do Subject. Representa a plataforma
 * de vídeo on-demand (ex.: Netflix).
 *
 * Mantém um mapa de gênero → lista de observers, permitindo
 * notificação seletiva: apenas usuários inscritos no gênero
 * do conteúdo adicionado são notificados.
 */
public class PlataformaStreaming implements Subject {

    private final String nomePlataforma;

    // Mapa: cada gênero possui sua lista independente de observers
    private final Map<GeneroConteudo, List<Observer>> observersPorGenero;

    // Catálogo completo de conteúdos adicionados
    private final List<Conteudo> catalogo;

    public PlataformaStreaming(String nomePlataforma) {
        this.nomePlataforma = nomePlataforma;
        this.catalogo = new ArrayList<>();

        // Inicializa uma lista vazia para cada gênero
        this.observersPorGenero = new EnumMap<>(GeneroConteudo.class);
        for (GeneroConteudo genero : GeneroConteudo.values()) {
            observersPorGenero.put(genero, new ArrayList<>());
        }
    }

    // -------------------------------------------------------
    // Subject interface
    // -------------------------------------------------------

    @Override
    public void addObserver(Observer observer, GeneroConteudo genero) {
        List<Observer> lista = observersPorGenero.get(genero);
        if (!lista.contains(observer)) {
            lista.add(observer);
        }
    }

    @Override
    public void removeObserver(Observer observer, GeneroConteudo genero) {
        observersPorGenero.get(genero).remove(observer);
    }

    @Override
    public void notifyObservers(Conteudo conteudo) {
        List<Observer> interessados = observersPorGenero.get(conteudo.getGenero());
        System.out.println("\nNotificando " + interessados.size()
                + " assinante(s) do genero [" + conteudo.getGenero() + "]:");
        for (Observer obs : interessados) {
            obs.update(conteudo);
        }
    }

    // -------------------------------------------------------
    // Operação principal da plataforma
    // -------------------------------------------------------

    /**
     * Adiciona um novo conteúdo ao catálogo e dispara as notificações.
     */
    public void adicionarConteudo(Conteudo conteudo) {
        catalogo.add(conteudo);
        System.out.println("\n[" + nomePlataforma + "] Novo conteudo adicionado: "
                + conteudo);
        notifyObservers(conteudo);
    }

    // -------------------------------------------------------
    // Utilitários
    // -------------------------------------------------------

    public String getNomePlataforma() {
        return nomePlataforma;
    }

    public List<Conteudo> getCatalogo() {
        return catalogo;
    }
}
