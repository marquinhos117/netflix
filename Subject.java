package observer;

/**
 * ============================================================
 * INTERFACE SUBJECT — papel: "Sujeito / Publisher"
 * ============================================================
 * Define o contrato da plataforma de streaming como publicadora
 * de eventos. Permite adicionar, remover e notificar Observers
 * por gênero de conteúdo.
 */
public interface Subject {

    /**
     * Inscreve um Observer para receber notificações de um gênero.
     *
     * @param observer Observer a ser inscrito.
     * @param genero   Gênero de interesse do Observer.
     */
    void addObserver(Observer observer, GeneroConteudo genero);

    /**
     * Remove a inscrição de um Observer de um gênero específico.
     *
     * @param observer Observer a ser removido.
     * @param genero   Gênero do qual deseja se desinscrever.
     */
    void removeObserver(Observer observer, GeneroConteudo genero);

    /**
     * Notifica apenas os Observers inscritos no gênero do conteúdo.
     *
     * @param conteudo Conteúdo recém-adicionado à plataforma.
     */
    void notifyObservers(Conteudo conteudo);
}
