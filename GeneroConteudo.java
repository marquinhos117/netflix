package observer;

/**
 * Enum que representa os gêneros disponíveis na plataforma.
 * Cada usuário poderá se inscrever em um ou mais gêneros.
 */
public enum GeneroConteudo {
    ACAO("Ação"),
    COMEDIA("Comédia"),
    TERROR("Terror"),
    ANIME("Anime"),
    FICCAO_CIENTIFICA("Ficção Científica");

    private final String descricao;

    GeneroConteudo(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
