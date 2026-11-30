package biblioteca;

public class Libro {

    private String titulo;
    private String autor;
    private int anioPublicado;
    private boolean prestado;

    public Libro(String titulo, String autor, int anioPublicado){

        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicado = anioPublicado;
        this.prestado = false;
    }

    public String getTitulo(){
        return this.titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnioPublicado() {
        return anioPublicado;
    }

    public boolean isPrestado() {
        return prestado;
    }


    public boolean prestar(){

        if (prestado) {
            return false;
        }
        prestado = true;

        return prestado;
    }

    public boolean devolver(){

        if (!prestado) {
            return false;
        }
        prestado = false;

        return true;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", anioPublicado=" + anioPublicado +
                ", prestado=" + prestado +
                '}';
    }
}

