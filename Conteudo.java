package observer;

/**
 * Representa um conteúdo (filme ou série) da plataforma.
 * Carrega informações que serão enviadas aos observadores inscritos.
 */
public class Conteudo {
    private final String titulo;
    private final GeneroConteudo genero;
    private final TipoConteudo tipo;
    private final String descricao;

    public Conteudo(String titulo, GeneroConteudo genero, TipoConteudo tipo, String descricao) {
        this.titulo = titulo;
        this.genero = genero;
        this.tipo = tipo;
        this.descricao = descricao;
    }

    public String getTitulo()           { return titulo; }
    public GeneroConteudo getGenero()   { return genero; }
    public TipoConteudo getTipo()       { return tipo; }
    public String getDescricao()        { return descricao; }

    @Override
    public String toString() {
        return String.format("[%s] \"%s\" (%s) — %s", tipo, titulo, genero, descricao);
    }
}
