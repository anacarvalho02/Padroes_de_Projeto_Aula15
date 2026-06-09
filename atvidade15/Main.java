public class Main {

    public static void main(String[] args) {

        Plataforma plataforma = new Plataforma();

        Usuario alice = new Usuario("Ana");
        Usuario bob = new Usuario("Arthur");
        Usuario carol = new Usuario("Carol");
        Usuario daniel = new Usuario("Daniel");
        Usuario eva = new Usuario("Harry");

        plataforma.inscrever(alice, Genero.ACAO);
        plataforma.inscrever(alice, Genero.FICCAO_CIENTIFICA);

        plataforma.inscrever(bob, Genero.COMEDIA);
        plataforma.inscrever(bob, Genero.ANIME);

        plataforma.inscrever(carol, Genero.TERROR);
        plataforma.inscrever(carol, Genero.ACAO);

        plataforma.inscrever(daniel, Genero.ANIME);
        plataforma.inscrever(daniel, Genero.FICCAO_CIENTIFICA);
        plataforma.inscrever(daniel, Genero.ACAO);

        plataforma.inscrever(eva, Genero.COMEDIA);
        plataforma.inscrever(eva, Genero.TERROR);
        plataforma.inscrever(eva, Genero.ANIME);

        plataforma.adicionarConteudo("Transformers", Genero.ACAO);
        plataforma.adicionarConteudo("Hunter x Hunter", Genero.ANIME);
        plataforma.adicionarConteudo("Interestelar", Genero.FICCAO_CIENTIFICA);
        plataforma.adicionarConteudo("It - A Coisa", Genero.TERROR);
        plataforma.adicionarConteudo("Gente Grande", Genero.COMEDIA);

        System.out.println("\n--- Bob cancela inscrição em ANIME ---");
        plataforma.desinscrever(bob, Genero.ANIME);

        plataforma.adicionarConteudo("Attack on Titan", Genero.ANIME);
    }
}
