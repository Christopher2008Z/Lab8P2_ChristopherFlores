package lab8p2_christopherflores;

public class Libro {
    String Titulo;
    String Autor;
    int Año;
    String Gen;

    public Libro(String Titulo, String Autor, int Año, String Gen) {
        this.Titulo = Titulo;
        this.Autor = Autor;
        this.Año = Año;
        this.Gen = Gen;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String Titulo) {
        this.Titulo = Titulo;
    }

    public String getAutor() {
        return Autor;
    }

    public void setAutor(String Autor) {
        this.Autor = Autor;
    }

    public int getAño() {
        return Año;
    }

    public void setAño(int Año) {
        this.Año = Año;
    }

    public String getGen() {
        return Gen;
    }

    public void setGen(String Gen) {
        this.Gen = Gen;
    }

    @Override
    public String toString() {
        return "Libro{" + "Titulo=" + Titulo + ", Autor=" + Autor + ", A\u00f1o=" + Año + ", Gen=" + Gen + '}';
    }
    
    
}
