package biblioteca;

import java.util.Locale;
import java.util.Scanner;

public class Biblioteca {

    private Libro libro1;
    private Libro libro2;
    private Libro libro3;
    private Socio socio;

    public Biblioteca(){

        libro1 = new Libro("1", "Miguel de Cervantes", 1605);
        libro2 = new Libro("2", "Gustavo Adolfo Bécquer", 1871);
        libro3 = new Libro("3", "Carlos Ruiz Zafón", 2001);
        socio = new Socio("Laura Pérez", 1);

    }

    public Libro buscarLibroPorTitulo(String titulo){

        if (libro1.getTitulo().equalsIgnoreCase(titulo)){
            return libro1;
        }
        if (libro2.getTitulo().equalsIgnoreCase(titulo)){
            return libro2;
        }
        if (libro3.getTitulo().equalsIgnoreCase(titulo)){
            return libro3;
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

    public void mostrarSocio(){

        System.out.println(socio);
    }


    public void simularMultas(Scanner sc) {
        System.out.print("Días de retraso: ");
        int dias = sc.nextInt();
        System.out.print("Multa diaria: ");
        double multaDiaria = sc.nextDouble();
        sc.nextLine();

        if (dias < 0 || multaDiaria < 0) {
            System.out.println("Los valores no pueden ser negativos.");
            return;
        }

        double multaTotal = 0;
        for (int dia = 1; dia <= dias; dia++) {
            multaTotal += multaDiaria;
            System.out.println("Día " + dia + ": " + multaTotal + " €");
        }
        System.out.println("Multa total: " + multaTotal + " €");

        if (multaTotal > 10) {
            System.out.println("¡Aviso! La multa supera los 10 €.");
        }

        double pendiente = multaTotal;
        while (pendiente > 0) {
            System.out.print("Introduce el pago: ");
            double pago = sc.nextDouble();
            sc.nextLine();
            if (pago <= 0) {
                System.out.println("El pago debe ser mayor que 0.");
                continue;
            }
            pendiente -= pago;
            if (pendiente > 0) {
                System.out.println("Quedan por pagar: " + pendiente + " €");
            }
        }
        System.out.println("Multa saldada.");
    }


}
