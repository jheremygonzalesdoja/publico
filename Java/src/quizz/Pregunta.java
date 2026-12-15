package quizz;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Pregunta {

    private String enunciado;
    private String[] respuestas;
    private int respuestaCorrecta;
    private String categoria;
    private String dificultad;
    private String pista;

    public Pregunta(String enunciado, String[] respuestas, int respuestaCorrecta,
                    String categoria, String dificultad, String pista) {

        if (respuestas == null || respuestas.length != 4) {
            throw new IllegalArgumentException("Cada pregunta necesita exactamente 4 respuestas.");
        }
        if (respuestaCorrecta < 1 || respuestaCorrecta > 4) {
            throw new IllegalArgumentException("La respuesta correcta debe ser un número del 1 al 4.");
        }
        this.enunciado = enunciado;
        this.respuestas = respuestas.clone();
        this.respuestaCorrecta = respuestaCorrecta;
        this.categoria = categoria;
        this.dificultad = dificultad.toUpperCase();
        this.pista = pista;
    }

    public String getEnunciado() {
        return this.enunciado;
    }

    public int getRespuestaCorrecta() {
        return respuestaCorrecta;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDificultad() {
        return dificultad;
    }

    public String getTextoRespuestaCorrecta(){
        return respuestas[respuestaCorrecta -1];
    }

    public int getPuntosAciertos(){
        switch (dificultad){
            case "FACIL" -> {
                return 10;
            }
            case "MEDIA"->{
                return 20;
            }
            case "DIFICIL"->{
                return 30;
            }
            default -> {
                return 0;
            }
        }
   }

    private boolean comprobarRespuesta(int opcion) {

        return opcion == respuestaCorrecta;

    }

    public void mostrarPregunta(){
        mostrarPregunta(new boolean[4]);
    }

    public void mostrarPregunta(boolean[] ocultas){

        System.out.println(enunciado);
        System.out.println();

        for (int i = 0; i < respuestas.length; i++){
            if (!ocultas[i]){
                System.out.println((i + 1) + ". " + respuestas[i]);
            }
        }
        System.out.println();
    }

    private void mostrarPista(){
        System.out.println("pista = " + pista);
    }


}
