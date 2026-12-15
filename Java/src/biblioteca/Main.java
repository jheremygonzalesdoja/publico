package biblioteca;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        appBiblioteca();
    }

    public static void appBiblioteca(){
        boolean salir =false ;
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
       do {
            int menu = mostrarMenu(sc);
            salir = opcionesMenu(menu, sc, biblioteca);
        } while (!salir);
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

        System.out.print("elige una opcion: ");

        return Integer.parseInt(sc.nextLine());
    }

    public static boolean opcionesMenu(int menu, Scanner sc,Biblioteca biblioteca){

        boolean salir = false;

        switch (menu){
            case 0 ->{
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
                System.out.println("libros disponibles " +
                        biblioteca.contarDisponibles());
            }
            case 5 -> {
                biblioteca.mostrarSocio();
            }


        }

        return salir;
    }


}



