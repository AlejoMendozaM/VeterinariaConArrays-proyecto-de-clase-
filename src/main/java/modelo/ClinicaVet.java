package modelo;

import java.util.ArrayList;

/**
 * Clase contenedora. RF1 ya esta hecho. En la clase escribimos juntos RF2 y
 * RF3, en este orden: PASO 1. Metodos auxiliares (los "buscadores") PASO 2. RF2
 * registrarIngreso PASO 3. RF3 reubicar
 */

/**
 * hecho por alejoMendoza, orgulloso de que por fin pude entender la logica de los rf´s
 */

public class ClinicaVet {

    private ArrayList<Espacio> espacios;
    private ArrayList<Ingreso> ingresos;
    private int consecutivo;

    public ClinicaVet() {
        espacios = new ArrayList<>();
        ingresos = new ArrayList<>();
        consecutivo = 0;
    }

    // ===================== RF1 (ya hecho) =====================
    public String crearEspacios() {
        if (!espacios.isEmpty()) {
            return "ERROR: los espacios ya fueron creados";
        }
        espacios.add(new Espacio("E1", "Perro", 30));
        espacios.add(new Espacio("E2", "Perro", 20));
        espacios.add(new Espacio("E3", "Gato", 10));
        espacios.add(new Espacio("E4", "Gato", 12));
        String r = "ESPACIOS CREADOS";
        for (Espacio e : espacios) {
            r += "\n   " + e;
        }
        return r;
    }

    public String verEstado() {
        if (espacios.isEmpty()) {
            return "Aun no se han creado los espacios";
        }
        String r = "ESPACIOS";
        for (Espacio e : espacios) {
            r += "\n   " + e;
        }
        r += "\nINGRESOS (" + ingresos.size() + ")";
        for (Ingreso i : ingresos) {
            r += "\n   " + i;
        }
        return r;
    }

    // ===================== PASO 1: metodos auxiliares =====================
    // buscarEspacio(String codigo)         -> Espacio o null
    private Espacio buscarEspacio(String codigo) {
        if (espacios.isEmpty()) {
            return null;
        }
        for (Espacio e : espacios) {
            if (e.getCodigo().equalsIgnoreCase(codigo)) {
                return e;
            }
        }
        return null;
    }

    // buscarMascota(String codigo)         -> Mascota o null
    private Mascota buscarMascota(String codigoMascota) {
        for (Ingreso i : ingresos) {
            if (i.getMascota().getCodigo().equalsIgnoreCase(codigoMascota)) {
                return i.getMascota();
            }
        }
        return null;
    }

    // buscarIngresoVigente(Espacio e)      -> Ingreso o null
    private Ingreso buscarIngresoVigente(Espacio e) {
        for (Ingreso i : ingresos) {
            if (i.getEspacio() == e && (i.getEstado().equals("ACTIVO") || i.getEstado().equals("REUBICADO"))) {
                return i;
            }
        }
        return null;
    }

    // buscarEspacioCompatible(Mascota m)   -> Espacio o null
    private Espacio buscarEspacioCompatible(Mascota m) {
        for (Espacio e : espacios) {
            if (e.admite(m)) {
                return e;
            }
        }
        return null;
    }

    // ===================== PASO 2: RF2 =====================
    public String registrarIngreso(String codigoMascota, String nombre, String tipo, double peso, String codigoEspacio) {
        
        if(espacios.isEmpty()) return "ERROR: Cree los espacios primero";
        
        if(ingresos.size() >= 3) return "ERROR: Todos los ingresos están llenos"; 
        
        Espacio espacio = buscarEspacio(codigoEspacio);
        
        if(espacio == null) return "El espacio: " +codigoEspacio+ " no existe";       

        if(!espacio.getEstado().equals("DISPONIBLE")) return "ERROR: El espacio " + espacio.getCodigo() + " no esta disponible";
                
        if(!espacio.getTipoPermitido().equalsIgnoreCase(tipo)) return "ERROR: El tipo de mascota no está permitido";
        
        if(espacio.getPesoMaximo()<peso) return "ERROR: El peso de la mascota excede nuestros espacios";
        
        Mascota buscar = buscarMascota(codigoMascota);
        if(buscar != null) return "ERROR: El codigo de la mascota no puede estar repetido";
        
        buscar = new Mascota(codigoMascota, nombre, tipo, peso);
        consecutivo++;
        Ingreso ingreso = new Ingreso(consecutivo, buscar, espacio);
        ingresos.add(ingreso);
        espacio.setEstado("OCUPADO");
        
        return "REGISTRO EXITOSO\n" + ingreso;
    }

    // ===================== PASO 3: RF3 =====================
    public String reubicar(String codigoEspacio) {
        
        Espacio espacioAfectado = buscarEspacio(codigoEspacio);
        if(espacioAfectado == null) return "ERROR: El espacio afectado no existe.";
        
        if(!espacioAfectado.getEstado().equalsIgnoreCase("OCUPADO")) return "ERROR: El espacio afectado no se encuentra ocupado";
        
        Ingreso ingresoBuscado = buscarIngresoVigente(espacioAfectado);
        if(ingresoBuscado == null || !ingresoBuscado.getEstado().equalsIgnoreCase("ACTIVO")) return "ERROR: El ingreso del espacio afectado no esta activo";
        
        espacioAfectado.setEstado("MANTENIMIENTO");
        
        Mascota mascotaAfectada = ingresoBuscado.getMascota();
        Espacio nuevoEspacio = buscarEspacioCompatible(mascotaAfectada);
        
        String reporte = "REUBICACIÓN POR MANTENIMIENTO\n";
        reporte += "Ingreso No.: " + ingresoBuscado.getNumero() + " | Mascota: " + mascotaAfectada.getNombre()
            + " (" + mascotaAfectada.getTipo() + ", " + mascotaAfectada.getPeso() + " kg)\n";
        
        if(nuevoEspacio == null){
            ingresoBuscado.setEstado("PENDIENTE DE TRASLADO");
            reporte += "Espacio afectado: " +espacioAfectado.getCodigo()+ " | Nuevo espacio: Por definir. \n" ;
            reporte += "Estado del ingreso: " +ingresoBuscado.getEstado()+ "\n";
            reporte += "Resultado: REUBICACION PENDIENTE";
            return reporte;
            
        }else{
            ingresoBuscado.setEspacio(nuevoEspacio);
            nuevoEspacio.setEstado("OCUPADO");
            ingresoBuscado.setEstado("REUBICADO");
            reporte += "Espacio afectado: " +espacioAfectado.getCodigo()+ " | Nuevo espacio: " +nuevoEspacio.getCodigo()+ "\n";
            reporte += "Estado del ingreso:" +ingresoBuscado.getEstado()+ "\n";
            reporte += "Resultado: REUBICACION EXITOSA";
            return reporte;
        }
        
    }
}
