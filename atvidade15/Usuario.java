public class Usuario implements Observer {

    private String nome;

    public Usuario(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizar(String titulo, Genero genero) {
        System.out.println("  -> Notificação para " + nome + ": \"" + titulo + "\" (" + genero + ") já está disponível!");
    }

    public String getNome() {
        return nome;
    }
}
