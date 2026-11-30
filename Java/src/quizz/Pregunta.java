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

    public Pregunta(){

    }


    public Pregunta(String enunciado, String[] respuestas,
                    int respuestaCorrecta, String dificultad, String categoria, String pista) {
        this.enunciado = enunciado;
        this.respuestas = respuestas;
        this.respuestaCorrecta = respuestaCorrecta;
        this.dificultad = dificultad;
        this.categoria = categoria;
        this.pista = pista;
    }

    public String getEnunciado() {
        return this.enunciado;
    }

    public void setEnunciado(String enunciado) {
        this.enunciado = enunciado;
    }

    public String[] getRespuestas() {
        return respuestas;
    }

    public void setRespuestas(String[] respuestas) {
        this.respuestas = respuestas;
    }

    public int getRespuestaCorrecta() {
        return respuestaCorrecta;
    }

    public void setRespuestaCorrecta(int respuestaCorrecta) {
        this.respuestaCorrecta = respuestaCorrecta;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDificultad() {
        return dificultad;
    }

    public void setDificultad(String dificultad) {
        this.dificultad = dificultad;
    }

    public String getPista() {
        return pista;
    }

    public void setPista(String pista) {
        this.pista = pista;
    }

    private void comprobarRespuesta(String[] respuestas, int respuestaCorrecta, Scanner sc) {

        for (int i = 0; i > 1; i++ ){ // solo repite una sola vez

            respuestas[i] = sc.nextLine(); // usuario pone respuesta 2
            int aux = Integer.parseInt(respuestas[i]); // lo pasamos a un int

            if (aux == respuestaCorrecta){ //aux es igual a repuesta correcta true

               System.out.println("Respuesta correcta" + respuestaCorrecta);

           }
        }

    }

    public List<Pregunta> mostrarPretunga(){

        List<Pregunta> preguntas = new ArrayList<>();

        preguntas.add(new Pregunta("2+2", new String[]{"1","4","10","0"}, 1,
                "facil","mate","<5"));

        return preguntas;
    }

    private void mostrarPista(){
        System.out.println("pista = " + pista);
    }


}
