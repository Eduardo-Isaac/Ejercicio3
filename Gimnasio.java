public class Gimnasio {
// Atributos privados - arreglos dinámicos
    private Miembro[] miembros;
    private Entrenador[] entrenadores;
    private Rutina[] rutinas;
    private int cantidadMiembros;
    private int cantidadEntrenadores;
    private int cantidadRutinas;
    
// Contadores para IDs únicos
    private int siguienteIdMiembro;
    private int siguienteIdEntrenador;
    private int siguienteIdRutina;
    
//constructor
    public Gimnasio() {
//inicia los arreglos con espacio pequeño
        miembros = new Miembro[2];
        entrenadores = new Entrenador[2];
        rutinas = new Rutina[2];
        
//esto inicia los contadores
        cantidadMiembros = 0;
        cantidadEntrenadores = 0;
        cantidadRutinas = 0;
        
//inicia ids
        siguienteIdMiembro = 1;
        siguienteIdEntrenador = 1;
        siguienteIdRutina = 1;
    }
    
//esto sirve para registrar a un nuevo miembro
    public void registrarMiembro(String nombre, String tipoMembresia) {
//ve si necesita redimensionar
        if (cantidadMiembros >= miembros.length) {
            redimensionarMiembros();
        }
        
//crea el nuevo miembro
        Miembro nuevoMiembro = new Miembro(nombre, siguienteIdMiembro, tipoMembresia);
        miembros[cantidadMiembros] = nuevoMiembro;
        cantidadMiembros++;
        siguienteIdMiembro++;
    }
    
//registra un nuevp entrenador
    public void registrarEntrenador(String nombre, String especialidad) {
// Verificar si necesita redimensionar el arreglo
        if (cantidadEntrenadores >= entrenadores.length) {
            redimensionarEntrenadores();
        }
        
//crea el nuevo entrenador
        Entrenador nuevoEntrenador = new Entrenador(nombre, siguienteIdEntrenador, especialidad);
        entrenadores[cantidadEntrenadores] = nuevoEntrenador;
        cantidadEntrenadores++;
        siguienteIdEntrenador++;
    }
    
//crea una rutina nueva
    public void crearRutina(String nombre, String descripcion) {
//ve si se necesita redimensionar
        if (cantidadRutinas >= rutinas.length) {
            redimensionarRutinas();
        }
        
//crea la nueva rutina y la arregla
        Rutina nuevaRutina = new Rutina(nombre, siguienteIdRutina, descripcion);
        rutinas[cantidadRutinas] = nuevaRutina;
        cantidadRutinas++;
        siguienteIdRutina++;
    }
    
//asigna un nuevo entrenador a un miembro
    public boolean asignarEntrenador(int idMiembro, int idEntrenador) {
        Miembro miembro = buscarMiembro(idMiembro);
        Entrenador entrenador = buscarEntrenador(idEntrenador);
        
        if (miembro != null && entrenador != null) {
            miembro.setEntrenadorAsignado(entrenador);
            entrenador.incrementarAlumnos();
            return true;
        }
        return false;
    }

//asignar rutina a un miembro
    public boolean asignarRutina(int idMiembro, int idRutina) {
        Miembro miembro = buscarMiembro(idMiembro);
        Rutina rutina = buscarRutina(idRutina);
        
        if (miembro != null && rutina != null && rutina.isActiva()) {
            miembro.setRutinaAsignada(rutina);
            rutina.incrementarPracticantes();
            return true;
        }
        return false;
    }
    
//encuentra la rutina mas practicada
    public Rutina getRutinaMasPracticada() {
        if (cantidadRutinas == 0) return null;
        
        Rutina rutinaMasPracticada = rutinas[0];
        for (int i = 1; i < cantidadRutinas; i++) {
            if (rutinas[i].getCantidadPracticantes() > rutinaMasPracticada.getCantidadPracticantes()) {
                rutinaMasPracticada = rutinas[i];
            }
        }
        return rutinaMasPracticada;
    }
    
//contar rutinas activas
    public int contarRutinasActivas() {
        int contador = 0;
        for (int i = 0; i < cantidadRutinas; i++) {
            if (rutinas[i].isActiva()) {
                contador++;
            }
        }
        return contador;
    }
    
//encontrar el entrenador con más alumnos
    public Entrenador getEntrenadorConMasAlumnos() {
        if (cantidadEntrenadores == 0) return null;
        
        Entrenador entrenadorConMasAlumnos = entrenadores[0];
        for (int i = 1; i < cantidadEntrenadores; i++) {
            if (entrenadores[i].getCantidadAlumnos() > entrenadorConMasAlumnos.getCantidadAlumnos()) {
                entrenadorConMasAlumnos = entrenadores[i];
            }
        }
        return entrenadorConMasAlumnos;
    }
    
//búsqueda privados
    private Miembro buscarMiembro(int id) {
        for (int i = 0; i < cantidadMiembros; i++) {
            if (miembros[i].getId() == id) {
                return miembros[i];
            }
        }
        return null;
    }
    
    private Entrenador buscarEntrenador(int id) {
        for (int i = 0; i < cantidadEntrenadores; i++) {
            if (entrenadores[i].getId() == id) {
                return entrenadores[i];
            }
        }
        return null;
    }
    
    private Rutina buscarRutina(int id) {
        for (int i = 0; i < cantidadRutinas; i++) {
            if (rutinas[i].getId() == id) {
                return rutinas[i];
            }
        }
        return null;
    }
    
//redimensionar arreglos pero con diferencia que cuando se llenan
    private void redimensionarMiembros() {
        Miembro[] nuevoArreglo = new Miembro[miembros.length * 2];
        for (int i = 0; i < cantidadMiembros; i++) {
            nuevoArreglo[i] = miembros[i];
        }
        miembros = nuevoArreglo;
    }
    
    private void redimensionarEntrenadores() {
        Entrenador[] nuevoArreglo = new Entrenador[entrenadores.length * 2];
        for (int i = 0; i < cantidadEntrenadores; i++) {
            nuevoArreglo[i] = entrenadores[i];
        }
        entrenadores = nuevoArreglo;
    }
    
    private void redimensionarRutinas() {
        Rutina[] nuevoArreglo = new Rutina[rutinas.length * 2];
        for (int i = 0; i < cantidadRutinas; i++) {
            nuevoArreglo[i] = rutinas[i];
        }
        rutinas = nuevoArreglo;
    }
    
//mostrar listas
    public void mostrarMiembros() {
        if (cantidadMiembros == 0) {
            System.out.println("no hay miembros registrados :(");
            return;
        }
        
        System.out.println("miembros");
        for (int i = 0; i < cantidadMiembros; i++) {
            System.out.println(miembros[i].toString());
        }
    }
    
    public void mostrarEntrenadores() {
        if (cantidadEntrenadores == 0) {
            System.out.println("no hay entrenadores registrados :(");
            return;
        }
        
        System.out.println("entrenadores");
        for (int i = 0; i < cantidadEntrenadores; i++) {
            System.out.println(entrenadores[i].toString());
        }
    }
    
    public void mostrarRutinas() {
        if (cantidadRutinas == 0) {
            System.out.println("no hay rutinas registradas :(");
            return;
        }
        
        System.out.println("rutinas");
        for (int i = 0; i < cantidadRutinas; i++) {
            System.out.println(rutinas[i].toString());
        }
    }
}