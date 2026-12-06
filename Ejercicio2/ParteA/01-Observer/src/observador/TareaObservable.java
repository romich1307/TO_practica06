package observador;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TareaObservable implements Sujeto {
    private final String titulo;
    private Estado estado = Estado.PENDIENTE;
    private final ArrayList<Observador> observadores = new ArrayList<>();

    public TareaObservable(String titulo) { this.titulo = titulo; }
    public String titulo() { return titulo; }
    public Estado estado() { return estado; }

    @Override public void suscribir(Observador observador) {
        if (!observadores.contains(observador)) observadores.add(observador);
    }

    @Override public void desuscribir(Observador observador) { observadores.remove(observador); }

    public void cambiarEstado(Estado nuevo) {
        if (estado == nuevo) return;
        var cambio = new Cambio(titulo, estado, nuevo, LocalDateTime.now());
        estado = nuevo;
        notificar(cambio);
    }

    private void notificar(Cambio cambio) {
        List.copyOf(observadores).forEach(observador -> observador.actualizar(cambio));
    }
}
