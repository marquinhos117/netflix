package observer;

/**
 * ============================================================
 * CONCRETE OBSERVER 2 — SistemaEmail
 * ============================================================
 * Representa o serviço de e-mail da plataforma. É inscrito em
 * TODOS os gêneros e registra cada notificação enviada.
 * Demonstra como múltiplos tipos de Observer podem coexistir.
 */
public class SistemaEmail implements Observer {

    private int totalEmailsEnviados = 0;

    /**
     * Inscreve o sistema de e-mail em todos os gêneros disponíveis.
     */
    public void inscreverEmTudo(PlataformaStreaming plataforma) {
        for (GeneroConteudo genero : GeneroConteudo.values()) {
            plataforma.addObserver(this, genero);
        }
        System.out.println("[OK] SistemaEmail inscrito em TODOS os generos (notificacao global).");
    }

    @Override
    public void update(Conteudo conteudo) {
        totalEmailsEnviados++;
        System.out.printf("   [email] #%d enviado: \"%s\" esta disponivel na plataforma!%n",
                totalEmailsEnviados, conteudo.getTitulo());
    }

    public int getTotalEmailsEnviados() {
        return totalEmailsEnviados;
    }
}
