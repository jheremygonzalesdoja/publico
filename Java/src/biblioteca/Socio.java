package biblioteca;

public class Socio {

    private String nombre;
    private int numeroSocio;
    private int librosPrestados = 0;

    public Socio(String nombre, int numeroSocio) {
        this.nombre = nombre;
        this.numeroSocio = numeroSocio;
        this.librosPrestados = 0;

    }

    public String getNombre() {
        return nombre;
    }

    public int getNumeroSocio() {
        return numeroSocio;
    }

    public int getLibrosPrestados() {
        return librosPrestados;
    }


    public boolean puedePedirPrestado(){

       return librosPrestados < 3;
    }

    public void registrarPrestamo(){

        librosPrestados++;
    }

    public void registrarDevolucion(){

        if (librosPrestados > 0){
            librosPrestados--;
        }
    }

    @Override
    public String toString(){
       return "nombre: " + nombre +
               " numeroSocio: " + numeroSocio +
               " liborsPrestados: " + librosPrestados +
               "/3";
    }

}
