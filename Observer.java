package observer;

/**
 * ============================================================
 * INTERFACE OBSERVER — papel: "Observador"
 * ============================================================
 * Define o contrato que todo assinante da plataforma deve
 * implementar. Quando o Subject (plataforma) publicar um novo
 * conteúdo, chamará este método em cada Observer inscrito.
 *
 * Princípio LSP (SOLID): qualquer ConcreteObserver pode
 * substituir outro sem quebrar o funcionamento do sistema,
 * pois todos obedecem a esta interface comum.
 */
public interface Observer {

    /**
     * Chamado pelo Subject sempre que um novo conteúdo
     * compatível com os gêneros inscritos pelo usuário
     * for adicionado à plataforma.
     *
     * @param conteudo O novo conteúdo adicionado.
     */
    void update(Conteudo conteudo);
}
