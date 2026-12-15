package quizz;


import java.util.ArrayList;
import java.util.Comparator;

public class GestorJudadores {

    private ArrayList<Jugador> jugadores;

    public void GestorJugadores() {
        jugadores = new ArrayList<>();
    }

    // Devuelve false si el nombre está vacío o ya existe (ignorando mayúsculas)
    public boolean registrarJugador(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return false;
        }
        if (buscarJugador(nombre) != null) {
            return false;
        }
        jugadores.add(new Jugador(nombre.trim()));
        return true;
    }

    // Devuelve el jugador o null si no existe
    public Jugador buscarJugador(String nombre) {
        if (nombre == null) {
            return null;
        }
        for (Jugador j : jugadores) {
            if (j.getNombre().equalsIgnoreCase(nombre.trim())) {
                return j;
            }
        }
        return null;
    }

    public void mostrarJugadores() {
        if (jugadores.isEmpty()) {
            System.out.println("No hay jugadores registrados.");
            return;
        }
        for (Jugador j : jugadores) {
            j.mostrarInformacion();
        }
    }

    public void mostrarClasificacion() {
        if (jugadores.isEmpty()) {
            System.out.println("No hay jugadores registrados.");
            return;
        }
        ArrayList<Jugador> copia = new ArrayList<>(jugadores);   // no alteramos el orden original
        copia.sort(Comparator.comparingInt(Jugador::getPuntuacionTotal).reversed());

        System.out.println("========== TOP 5 ==========");
        int limite = Math.min(5, copia.size());
        for (int i = 0; i < limite; i++) {
            Jugador j = copia.get(i);
            System.out.println((i + 1) + ". " + j.getNombre() + " - " + j.getPuntuacionTotal() + " puntos");
        }
    }
}



