package quizz;


import java.util.ArrayList;
import java.util.Collections;

public class GestorPreguntas {

    private ArrayList<Pregunta> preguntas;

    public GestorPreguntas() {
        preguntas = new ArrayList<>();
    }

    public void agregarPregunta(Pregunta p) {
        preguntas.add(p);
    }

    public int totalPreguntas() {
        return preguntas.size();
    }

    public ArrayList<Pregunta> buscarPorCategoria(String categoria) {
        ArrayList<Pregunta> resultado = new ArrayList<>();
        for (Pregunta p : preguntas) {
            if (p.getCategoria().equalsIgnoreCase(categoria)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public ArrayList<Pregunta> buscarPorDificultad(String dificultad) {
        ArrayList<Pregunta> resultado = new ArrayList<>();
        for (Pregunta p : preguntas) {
            if (p.getDificultad().equalsIgnoreCase(dificultad)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    // categoria o dificultad = null significa "sin filtrar por ese criterio"
    public ArrayList<Pregunta> obtenerPreguntasAleatorias(String categoria, String dificultad, int cantidad) {
        ArrayList<Pregunta> candidatas;
        if (categoria == null) {
            candidatas = new ArrayList<>(preguntas);
        } else {
            candidatas = buscarPorCategoria(categoria);
        }

        if (dificultad != null) {
            ArrayList<Pregunta> filtradas = new ArrayList<>();
            for (Pregunta p : candidatas) {
                if (p.getDificultad().equalsIgnoreCase(dificultad)) {
                    filtradas.add(p);
                }
            }
            candidatas = filtradas;
        }

        Collections.shuffle(candidatas);                  // orden aleatorio: no hay repetidas
        int n = Math.min(cantidad, candidatas.size());
        return new ArrayList<>(candidatas.subList(0, n)); // copia independiente
    }

    public void cargarPreguntas() {
        // ---------- INFORMÁTICA ----------
        agregarPregunta(new Pregunta("¿Qué significan las siglas CPU?",
                new String[] {"Central Processing Unit", "Computer Personal Unit", "Central Program Utility", "Control Processing Unit"},
                1, "Informática", "FÁCIL", "Es el «cerebro» del ordenador."));
        agregarPregunta(new Pregunta("¿Qué significan las siglas RAM?",
                new String[] {"Read Auto Memory", "Random Access Memory", "Rapid Access Module", "Remote Access Machine"},
                2, "Informática", "FÁCIL", "Es una memoria temporal y volátil."));
        agregarPregunta(new Pregunta("¿Qué protocolo utiliza HTTPS?",
                new String[] {"FTP", "HTTP", "HTTP sobre TLS", "SMTP"},
                3, "Informática", "MEDIA", "La «S» final significa Secure."));
        agregarPregunta(new Pregunta("¿Qué puerto utiliza por defecto el protocolo HTTP?",
                new String[] {"80", "443", "21", "25"},
                1, "Informática", "MEDIA", "HTTPS usa el 443; este es el de la versión sin cifrar."));
        agregarPregunta(new Pregunta("¿Qué es una máscara de subred?",
                new String[] {"Un programa que oculta la IP del equipo",
                        "Un valor que separa la parte de red y la parte de host de una IP",
                        "Un tipo de cable de red", "Un protocolo de cifrado"},
                2, "Informática", "DIFÍCIL", "Un ejemplo típico es 255.255.255.0."));
        agregarPregunta(new Pregunta("¿Cuántos bits tiene una dirección IPv6?",
                new String[] {"32", "64", "128", "256"},
                3, "Informática", "DIFÍCIL", "Es cuatro veces más larga que una dirección IPv4."));

        // ---------- MATEMÁTICAS ----------
        agregarPregunta(new Pregunta("¿Cuánto es 12 × 8?",
                new String[] {"86", "96", "108", "92"},
                2, "Matemáticas", "FÁCIL", "Piensa en 10 × 8 más 2 × 8."));
        agregarPregunta(new Pregunta("¿Cuánto es 25 + 37?",
                new String[] {"52", "72", "62", "64"},
                3, "Matemáticas", "FÁCIL", "Suma primero las decenas y luego las unidades."));
        agregarPregunta(new Pregunta("¿Cuál es la raíz cuadrada de 144?",
                new String[] {"10", "14", "11", "12"},
                4, "Matemáticas", "MEDIA", "Piensa en una docena."));
        agregarPregunta(new Pregunta("¿Cuál es el 20% de 250?",
                new String[] {"50", "25", "40", "60"},
                1, "Matemáticas", "MEDIA", "El 10% de 250 es 25."));
        agregarPregunta(new Pregunta("¿Cuánto es 15² - 5²?",
                new String[] {"150", "225", "200", "100"},
                3, "Matemáticas", "DIFÍCIL", "Calcula cada cuadrado por separado y resta."));
        agregarPregunta(new Pregunta("¿Cuánto es 2 elevado a 10?",
                new String[] {"1000", "1024", "512", "2048"},
                2, "Matemáticas", "DIFÍCIL", "Es el número de bytes de 1 KiB."));

        // ---------- VIDEOJUEGOS ----------
        agregarPregunta(new Pregunta("¿En qué compañía nació Mario?",
                new String[] {"Sega", "Nintendo", "Sony", "Atari"},
                2, "Videojuegos", "FÁCIL", "Empresa japonesa fundada en 1889 para fabricar naipes."));
        agregarPregunta(new Pregunta("¿Cómo se llama el protagonista de The Legend of Zelda?",
                new String[] {"Zelda", "Ganon", "Link", "Epona"},
                3, "Videojuegos", "FÁCIL", "No es la princesa."));
        agregarPregunta(new Pregunta("¿En qué región se ambienta Pokémon Rubí?",
                new String[] {"Kanto", "Johto", "Sinnoh", "Hoenn"},
                4, "Videojuegos", "MEDIA", "Pertenece a la tercera generación de la saga."));
        agregarPregunta(new Pregunta("¿Qué estudio desarrolló The Witcher 3: Wild Hunt?",
                new String[] {"CD Projekt Red", "Ubisoft", "Bethesda", "BioWare"},
                1, "Videojuegos", "MEDIA", "Es un estudio polaco."));
        agregarPregunta(new Pregunta("¿Qué sistema de geometría virtualizada incorpora Unreal Engine 5?",
                new String[] {"Havok", "Lumen", "PhysX", "Nanite"},
                4, "Videojuegos", "DIFÍCIL", "Su nombre recuerda a la escala «nano»."));
        agregarPregunta(new Pregunta("¿En qué año se lanzó la primera PlayStation en Japón?",
                new String[] {"1991", "1996", "1994", "1998"},
                3, "Videojuegos", "DIFÍCIL", "Salió en diciembre, antes que en Europa y en América."));

        // ---------- CULTURA GENERAL ----------
        agregarPregunta(new Pregunta("¿Cuál es la capital de Italia?",
                new String[] {"Milán", "Venecia", "Nápoles", "Roma"},
                4, "Cultura general", "FÁCIL", "Se la conoce como la Ciudad Eterna."));
        agregarPregunta(new Pregunta("¿Cuál es el océano más grande del planeta?",
                new String[] {"Atlántico", "Pacífico", "Índico", "Ártico"},
                2, "Cultura general", "FÁCIL", "Su nombre significa «tranquilo»."));
        agregarPregunta(new Pregunta("¿Quién pintó «Las Meninas»?",
                new String[] {"Goya", "Picasso", "Velázquez", "Dalí"},
                3, "Cultura general", "MEDIA", "Fue pintor de cámara del rey Felipe IV."));
        agregarPregunta(new Pregunta("¿En qué año llegó el ser humano a la Luna por primera vez?",
                new String[] {"1965", "1972", "1975", "1969"},
                4, "Cultura general", "MEDIA", "Fue la misión Apolo 11."));
        agregarPregunta(new Pregunta("¿Qué elemento químico tiene el símbolo Au?",
                new String[] {"Plata", "Oro", "Aluminio", "Argón"},
                2, "Cultura general", "DIFÍCIL", "Es un metal precioso de color amarillo."));
        agregarPregunta(new Pregunta("¿Qué acontecimiento desencadenó la Primera Guerra Mundial?",
                new String[] {"El hundimiento del Lusitania", "La Revolución rusa",
                        "El asesinato del archiduque Francisco Fernando", "El Tratado de Versalles"},
                3, "Cultura general", "DIFÍCIL", "Ocurrió en Sarajevo en 1914."));
    }
}


