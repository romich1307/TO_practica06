package observador;

public interface Sujeto {
    void suscribir(Observador observador);
    void desuscribir(Observador observador);
}
