public class Rutina {
//atributos privados
    private String nombre;
    private int id;
    private String descripcion;
    private int cantidadPracticantes;
    private boolean activa;
    
//constructor
    public Rutina(String nombre, int id, String descripcion) {
        this.nombre = nombre;
        this.id = id;
        this.descripcion = descripcion;
        this.cantidadPracticantes = 0; //esto significa que inicia sin practicantes
    }
    
//metodos getter
    public String getNombre() {
        return nombre;
    }
    
    public int getId() {
        return id;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public int getCantidadPracticantes() {
        return cantidadPracticantes;
    }
    
    public boolean isActiva() {
        return activa;
    }
    
    //mtodo para incrementar la cantidad de practicantes
    public void incrementarPracticantes() {
        cantidadPracticantes++;
    }
    
    //metodo para cambiar el estado de la rutina
    public void setActiva(boolean activa) {
        this.activa = activa;
    }
    
//mtodo toString para mostrar info
    public String toString() {
        String estado = activa ? "activa" : "inactiva";
        return "rutina: " + nombre + " (id: " + id + ") - " + estado + "practicantes: " + cantidadPracticantes + "descripcion: " + descripcion;
    }
}