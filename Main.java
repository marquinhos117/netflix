package observer;

// Classe principal pra testar o padrao Observer
// Simulando uma plataforma de streaming tipo Netflix
public class Main {

    public static void main(String[] args) {

        // criando a plataforma
        PlataformaStreaming plataforma = new PlataformaStreaming("StreamFlix");

        // criando os usuarios com os generos que cada um gosta
        Usuario alice  = new Usuario("Alice",  GeneroConteudo.ACAO, GeneroConteudo.FICCAO_CIENTIFICA);
        Usuario bruno  = new Usuario("Bruno",  GeneroConteudo.COMEDIA, GeneroConteudo.TERROR);
        Usuario carlos = new Usuario("Carlos", GeneroConteudo.ANIME);
        Usuario diana  = new Usuario("Diana",  GeneroConteudo.ACAO, GeneroConteudo.COMEDIA, GeneroConteudo.ANIME);
        Usuario eva    = new Usuario("Eva",    GeneroConteudo.TERROR, GeneroConteudo.FICCAO_CIENTIFICA);

        // sistema de email que avisa todo mundo
        SistemaEmail email = new SistemaEmail();

        System.out.println("=== inscrevendo os usuarios na plataforma ===");
        alice.inscreverNa(plataforma);
        bruno.inscreverNa(plataforma);
        carlos.inscreverNa(plataforma);
        diana.inscreverNa(plataforma);
        eva.inscreverNa(plataforma);
        email.inscreverEmTudo(plataforma);

        // adicionando filmes e series - isso dispara as notificacoes automaticamente
        System.out.println("\n=== adicionando conteudos na plataforma ===");

        // filme de acao - alice e diana devem receber
        plataforma.adicionarConteudo(new Conteudo(
                "Missao Impossivel 8",
                GeneroConteudo.ACAO,
                TipoConteudo.FILME,
                "Ethan Hunt em mais uma missao maluca"));

        // anime - carlos e diana devem receber
        plataforma.adicionarConteudo(new Conteudo(
                "Demon Slayer Temporada 4",
                GeneroConteudo.ANIME,
                TipoConteudo.SERIE,
                "Continua a historia do Tanjiro"));

        // terror - bruno e eva devem receber
        plataforma.adicionarConteudo(new Conteudo(
                "Hereditario 2",
                GeneroConteudo.TERROR,
                TipoConteudo.FILME,
                "Familia assombrada de novo"));

        // ficcao cientifica - alice e eva devem receber
        plataforma.adicionarConteudo(new Conteudo(
                "Black Mirror Temporada 7",
                GeneroConteudo.FICCAO_CIENTIFICA,
                TipoConteudo.SERIE,
                "Mais episodios perturbadores sobre tecnologia"));

        // comedia - bruno e diana devem receber
        plataforma.adicionarConteudo(new Conteudo(
                "Todo Mundo em Panico 6",
                GeneroConteudo.COMEDIA,
                TipoConteudo.FILME,
                "Mais parodias sem sentido"));

        // testando o cancelamento de inscricao
        // bruno nao quer mais receber terror e carlos passa a querer ficcao cientifica
        System.out.println("\n=== testando cancelamento e nova inscricao ===");
        bruno.removerGenero(plataforma, GeneroConteudo.TERROR);
        carlos.adicionarGenero(plataforma, GeneroConteudo.FICCAO_CIENTIFICA);

        // agora so eva deve receber esse de terror (bruno cancelou)
        plataforma.adicionarConteudo(new Conteudo(
                "A Quietude Parte 3",
                GeneroConteudo.TERROR,
                TipoConteudo.FILME,
                "O silencio ainda e perigoso"));

        // carlos e eva devem receber esse (carlos se inscreveu agora)
        plataforma.adicionarConteudo(new Conteudo(
                "Fundacao Temporada 3",
                GeneroConteudo.FICCAO_CIENTIFICA,
                TipoConteudo.SERIE,
                "A queda do Imperio Galactico continua"));

        // resumo
        System.out.println("\n=== fim do programa ===");
        System.out.println("Total de conteudos adicionados: " + plataforma.getCatalogo().size());
        System.out.println("Total de emails enviados: " + email.getTotalEmailsEnviados());
    }
}
