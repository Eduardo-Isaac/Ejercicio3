public class Miembro {
//atributos privs
    private String nombre;
    private int id;
    private String tipoMembresia;
    private Entrenador entrenadorAsignado;
    private Rutina rutinaAsignada;
    
//constructor
    public Miembro(String nombre, int id, String tipoMembresia) {
        this.nombre = nombre;
        this.id = id;
        this.tipoMembresia = tipoMembresia;
        this.entrenadorAsignado = null;
        this.rutinaAsignada = null;
    }
    
//metodo :D
    public String getNombre() {
        return nombre;
    }
    
    public int getId() {
        return id;
    }
    
    public String getTipoMembresia() {
        return tipoMembresia;
    }
    
    public Entrenador getEntrenadorAsignado() {
        return entrenadorAsignado;
    }
    
    public Rutina getRutinaAsignada() {
        return rutinaAsignada;
    }
    
//metodos para asignacion
    public void setEntrenadorAsignado(Entrenador entrenador) {
        this.entrenadorAsignado = entrenador;
    }
    
    public void setRutinaAsignada(Rutina rutina) {
        this.rutinaAsignada = rutina;
    }
    
//metodo tostring
    public String toString() {
        String info = "Miembro: " + nombre + " (ID: " + id + ") - " + tipoMembresia;
        if (entrenadorAsignado != null) {
            info += " - Entrenador: " + entrenadorAsignado.getNombre();
        }
        if (rutinaAsignada != null) {
            info += " - Rutina: " + rutinaAsignada.getNombre();
        }
        return info;
    }
}