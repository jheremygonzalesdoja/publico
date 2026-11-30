package biblioteca;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        appBiblioteca();
    }

    public static void appBiblioteca(){
        boolean salir = false;
        Scanner sc = new Scanner(System.in);
        while (!salir){
            int menu = mostrarMenu(sc);
            salir = opcionesMenu(menu, sc);
        }
    }

    public static int mostrarMenu(Scanner sc){

        System.out.println("""
                ==== BIBLIOTECA MUNICIPAL ====
                1. Ver catalago
                2. Prestar un libro
                3. Devolver un libro
                4. Ver libro disponibles
                5. Ver datos del socio
                0. salir
                """);

        return Integer.parseInt(sc.nextLine());
    }

    public static boolean opcionesMenu(int menu, Scanner sc){

        boolean salir = false;
        Biblioteca biblioteca = new Biblioteca();

        switch (menu){
            case 0 -> {
                System.out.println("Hasta pronto");
                salir = true;
            }
            case 1 -> biblioteca.mostrarCatalogo();
            case 2 -> {
                System.out.print("Titulo del libro: ");
                String tituloPrestado = sc.nextLine();
                System.out.println(biblioteca.prestarLibro(tituloPrestado));
            }
            case 3 -> {
                System.out.print("titulo del libro: ");
                String tituloDevolver = sc.nextLine();
                System.out.println(biblioteca.devolverLibro(tituloDevolver));
            }
            case 4 -> {
                System.out.println("libros disponibles" +
                        biblioteca.contarDisponibles());
            }
            case 5 -> {
                biblioteca.mostarSocio();
            }
        }

        return salir;
    }

    private static void verCatalogo(){

    }

}
