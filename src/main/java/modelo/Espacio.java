package modelo;

public class Espacio {
    private String codigo;
    private String tipoPermitido;   // Perro o Gato
    private double pesoMaximo;
    private String estado;          // DISPONIBLE, OCUPADO o MANTENIMIENTO

    public Espacio(String codigo, String tipoPermitido, double pesoMaximo) {
        this.codigo = codigo;
        this.tipoPermitido = tipoPermitido;
        this.pesoMaximo = pesoMaximo;
        this.estado = "DISPONIBLE";
    }

    public String getCodigo() { return codigo; }
    public String getTipoPermitido() { return tipoPermitido; }
    public double getPesoMaximo() { return pesoMaximo; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    // EN CLASE: escribiremos aqui el metodo admite(Mascota m)
    public boolean admite(Mascota m){
        if(!estado.equals("DISPONIBLE")){
            return false;
        }
        if(!m.getTipo().equals(tipoPermitido)){
            return false;
        }
        if(m.getPeso() >= pesoMaximo){
            return false;
        }
        return true;
    }
    
    @Override
    public String toString() {
        return codigo + " | " + tipoPermitido + " | max " + pesoMaximo + " kg | " + estado;
    }
}
