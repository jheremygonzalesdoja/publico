package biblioteca;

import java.util.Locale;
import java.util.Scanner;

public class Biblioteca {

    private Libro libro1;
    private Libro libro2;
    private Libro libro3;
    private Socio socio;

    public Biblioteca(){

        libro1 = new Libro("El Quijote", "Miguel de Cervantes", 1605);
        libro2 = new Libro("Rimas y leyendas", "Gustavo Adolfo Bécquer", 1871);
        libro3 = new Libro("La sombra del viento", "Carlos Ruiz Zafón", 2001);
        socio = new Socio("Laura Pérez", 1);

    }

    public Libro buscarLibroPorTitulo(String titulo){

        if (libro1.getTitulo().equalsIgnoreCase(titulo)){
            return libro1;
        }if (libro2.getTitulo().equalsIgnoreCase(titulo)){
            return libro2;
        }if (libro3.getTitulo().equalsIgnoreCase(titulo)){

        }

        return null;
    }

    public String prestarLibro(String titulo){

        if (titulo == null || titulo.trim().isEmpty()){
            return "El titulo no puede estar vacio";
        }

        Libro libro = buscarLibroPorTitulo(titulo.trim());
        if (libro == null){
            return "No existe ese libro";
        }
        if (libro.isPrestado()){
            return "no se puede prestar: el libbro ya esta prestado";
        }
        if (!socio.puedePedirPrestado()){
            return "no se puede prestar: el socio y tiene 3 libors";
        }

        libro.prestar();
        socio.registrarPrestamo();

        return "prestamo realizado. libros del socio: " +
                socio.getLibrosPrestados() + "/3";

    }

    public String devolverLibro(String titulo){

        if (titulo == null || titulo.trim().isEmpty()){
            return "El titulo no puede ser vacio";
        }

        Libro libro = buscarLibroPorTitulo(titulo.trim());
        if (libro == null){
            return  "no existe ningun libro con ese titulo";
        }
        if (!libro.devolver()){
            return "No se puede devolver: el libro no esta prestado";
        }

        socio.registrarDevolucion();
        return  "Devoluvion realiza. libros del socio: " +
                socio.getLibrosPrestados() + "/3";
    }

    public void mostrarCatalogo(){

        System.out.println(libro1);
        System.out.println(libro2);
        System.out.println(libro3);
    }

    public int contarDisponibles() {
        int disponibles = 0;

        if (!libro1.isPrestado()){
            disponibles++;
        }
        if (!libro2.isPrestado()){
            disponibles++;
        }
        if (!libro3.isPrestado()){
            disponibles++;
        }

        return disponibles;
    }

    public void mostarSocio(){
        System.out.println(socio);
    }
}
