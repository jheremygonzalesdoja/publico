package quizz;

import com.sun.nio.sctp.PeerAddressChangeNotification;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Jugador {

    private String nombre;
    private int puntuacionTotal;
    private int partidasJugadas;
    private int partidasGanadas;

    //constructores

    public Jugador(){

    }

    public Jugador(String nombre, int puntuacionTotal,
                   int partidasJugadas, int partidasGanadas){

        this.nombre = nombre;
        this.puntuacionTotal = puntuacionTotal;
        this.partidasJugadas = partidasJugadas;
        this.partidasGanadas = partidasGanadas;

    }

    //getters y setters

    public String getNombre() {
        return nombre;
    }

    public String setNombre(String nombre) {
        this.nombre = nombre;
        return nombre;
    }

    public int getPuntuacionTotal() {
        return puntuacionTotal;
    }

    public void setPuntuacionTotal(int puntuacionTotal) {
        this.puntuacionTotal = puntuacionTotal;
    }

    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    public void setPartidasJugadas(int partidasJugadas) {
        this.partidasJugadas = partidasJugadas;
    }

    public int getPartidasGanadas() {
        return partidasGanadas;
    }

    public void setPartidasGanadas(int partidasGanadas) {
        this.partidasGanadas = partidasGanadas;
    }

    public void sumarPuntos(){

        List<Jugador> puntos = registrarPartida();

        for (Jugador pt : puntos){

            Pregunta pregunta = new Pregunta();


            List<Pregunta> pb = pregunta.mostrarPretunga();

            for (Pregunta di : pb) {
                if (di.getDificultad().equals("facil")) { //true
                    System.out.println("se ejecuta");

                    pt.setPuntuacionTotal(10);
               ;
                }
            }
        }

        mostratInformacion();

    }

    public List<Jugador> registrarPartida(){

        List<Jugador> jugadores = new ArrayList<>();

        jugadores.add(new Jugador("leo",0,0,0));
        jugadores.add(new Jugador("juan",0,0,0));

        return jugadores;
    }

    public void mostratInformacion(){

        List<Jugador> jugadores = registrarPartida();


        for (Jugador pb: jugadores){
            System.out.println(pb.getNombre());
            System.out.println("puntuacionTotal = " + pb.getPuntuacionTotal());
            System.out.println("partidasJugadas = " + pb.getPartidasJugadas());
            System.out.println("partidasGanadas = " + pb.getPartidasGanadas());
        }



    }


}
