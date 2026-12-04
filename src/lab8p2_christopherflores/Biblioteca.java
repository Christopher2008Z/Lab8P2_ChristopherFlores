package lab8p2_christopherflores;


public class Biblioteca {
    String Nombre;
    String  Libro;

    public Biblioteca(String Nombre, String Libro) {
        this.Nombre = Nombre;
        this.Libro = Libro;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getLibro() {
        return Libro;
    }

    public void setLibro(String Libro) {
        this.Libro = Libro;
    }
    
    
}
