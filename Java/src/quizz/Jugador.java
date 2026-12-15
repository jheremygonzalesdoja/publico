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

    public Jugador(String nombre){

        this.nombre = nombre;
        this.puntuacionTotal = 0;
        this.partidasJugadas = 0;
        this.partidasGanadas = 0;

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

    public int getPartidasJugadas() {
        return partidasJugadas;
    }

    public int getPartidasGanadas() {
        return partidasGanadas;
    }





    public void sumarPuntos(int puntos){

      puntuacionTotal += puntos;
      if (puntuacionTotal < 0){
          puntuacionTotal = 0;
      }

    }

    public void registrarPartida(boolean ganada){

        partidasJugadas++;
        if (ganada) {
            partidasGanadas++;
        }
    }

    public void mostrarInformacion(){

        System.out.println("Jugador: " + nombre
                + " | Puntos: " + puntuacionTotal
                + " | Partidas: " + partidasJugadas
                + " | Ganadas: " + partidasGanadas);
    }


}
