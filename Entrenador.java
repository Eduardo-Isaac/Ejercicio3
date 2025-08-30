public class Entrenador {
//atributos privs
    private String nombre;
    private int id;
    private String especialidad;
    private int cantidadAlumnos;
    
//constructor
    public Entrenador(String nombre, int id, String especialidad) {
        this.nombre = nombre;
        this.id = id;
        this.especialidad = especialidad;
        this.cantidadAlumnos = 0; //esto es q inicia sin alumnos
    }
    
//metodo getter
    public String getNombre() {
        return nombre;
    }
    
    public int getId() {
        return id;
    }
    
    public String getEspecialidad() {
        return especialidad;
    }
    
    public int getCantidadAlumnos() {
        return cantidadAlumnos;
    }
    
//metodo para incrementar cantidad de alumnos
    public void incrementarAlumnos() {
        cantidadAlumnos++;
    }
    
//metodo mostrar informacion
    public String toString() {
        return "entrenador: " + nombre + " (id: " + id + ") - " + especialidad + "alumnos: " + cantidadAlumnos;
    }
}