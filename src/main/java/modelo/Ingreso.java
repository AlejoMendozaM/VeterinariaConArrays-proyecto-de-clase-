package modelo;

public class Ingreso {
    private int numero;
    private Mascota mascota;
    private Espacio espacio;
    private String estado;          // ACTIVO, REUBICADO o PENDIENTE DE TRASLADO

    public Ingreso(int numero, Mascota mascota, Espacio espacio) {
        this.numero = numero;
        this.mascota = mascota;
        this.espacio = espacio;
        this.estado = "ACTIVO";
    }

    public int getNumero() { return numero; }
    public Mascota getMascota() { return mascota; }
    public Espacio getEspacio() { return espacio; }
    public void setEspacio(Espacio espacio) { this.espacio = espacio; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "Ingreso " + numero + " | " + mascota + " | espacio " + espacio.getCodigo() + " | " + estado;
    }
}
