/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO_Colecciones;

/**
 *
 * @author David Martín Díaz
 */
public class Libro {

    private String titulo;
    private String autor;
    private int numPaginas;
    private double precio;
    private boolean prestado;

    public Libro(String titulo, String autor, int numPaginas, double precio, boolean prestado) {
        this.titulo = titulo;
        this.autor = autor;
        this.numPaginas = numPaginas;
        this.precio = precio;
        this.prestado = prestado;
    }

    public Libro(Libro copia) {
        this.titulo = copia.titulo;
        this.autor = copia.autor;
        this.numPaginas = copia.numPaginas;
        this.precio = copia.precio;
        this.prestado = copia.prestado;//True=Prestado
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {

        if (precio >= 0) {
            this.precio = precio;

        } else if (precio < 0) {
            System.out.println(" Solo se permitirá asignar valores mayores o iguales a 0.");
        }

    }

    public void setPrestado(boolean prestado) {
        this.prestado = prestado;
    }

}
