package observer;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.Set;

/**
 * ============================================================
 * CONCRETE OBSERVER 1 — Usuario
 * ============================================================
 * Representa um usuário da plataforma. Armazena seus gêneros
 * de interesse e recebe notificações apenas desses gêneros.
 *
 * O usuário se inscreve e se desinscreve diretamente na
 * plataforma através dos métodos de conveniência desta classe.
 */
public class Usuario implements Observer {

    private final String nome;

    // Gêneros nos quais este usuário está inscrito
    private final Set<GeneroConteudo> generosInscritos;

    public Usuario(String nome, GeneroConteudo... generos) {
        this.nome = nome;
        this.generosInscritos = EnumSet.noneOf(GeneroConteudo.class);
        this.generosInscritos.addAll(Arrays.asList(generos));
    }

    // -------------------------------------------------------
    // Gerenciamento de inscrições
    // -------------------------------------------------------

    /**
     * Inscreve este usuário na plataforma para todos os seus
     * gêneros de interesse em uma única chamada.
     */
    public void inscreverNa(PlataformaStreaming plataforma) {
        for (GeneroConteudo genero : generosInscritos) {
            plataforma.addObserver(this, genero);
        }
        System.out.println("[OK] " + nome + " inscrito nos generos: " + generosInscritos);
    }

    /**
     * Adiciona um novo gênero de interesse e registra na plataforma.
     */
    public void adicionarGenero(PlataformaStreaming plataforma, GeneroConteudo genero) {
        generosInscritos.add(genero);
        plataforma.addObserver(this, genero);
        System.out.println("[+] " + nome + " agora tambem recebe notificacoes de: " + genero);
    }

    /**
     * Remove um gênero de interesse e cancela o registro na plataforma.
     */
    public void removerGenero(PlataformaStreaming plataforma, GeneroConteudo genero) {
        generosInscritos.remove(genero);
        plataforma.removeObserver(this, genero);
        System.out.println("[-] " + nome + " cancelou notificacoes de: " + genero);
    }

    // -------------------------------------------------------
    // Observer interface
    // -------------------------------------------------------

    @Override
    public void update(Conteudo conteudo) {
        System.out.printf("   [notif] %-12s recebeu: %s%n", nome, conteudo.getTitulo());
    }

    // -------------------------------------------------------
    // Getters
    // -------------------------------------------------------

    public String getNome()                         { return nome; }
    public Set<GeneroConteudo> getGenerosInscritos(){ return generosInscritos; }
}
