public interface Subject {
    void inscrever(Observer observer, Genero genero);
    void desinscrever(Observer observer, Genero genero);
    void notificar(String titulo, Genero genero);
}
