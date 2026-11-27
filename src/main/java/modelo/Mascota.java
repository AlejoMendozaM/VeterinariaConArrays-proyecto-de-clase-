package modelo;

public class Mascota {
    private String codigo;
    private String nombre;
    private String tipo;     // Perro o Gato
    private double peso;

    public Mascota(String codigo, String nombre, String tipo, double peso) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.tipo = tipo;
        this.peso = peso;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public double getPeso() { return peso; }

    @Override
    public String toString() {
        return nombre + " (" + codigo + ", " + tipo + ", " + peso + " kg)";
    }
}
