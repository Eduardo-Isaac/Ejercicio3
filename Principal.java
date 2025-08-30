import java.util.Scanner;
public class Principal {
    
    public static void main(String[] args) {
        // Crear instancia del gimnasio
        Gimnasio gimnasio = new Gimnasio();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("GIMNASIO LA BENDICION DE DIOS");

        
        int opcion;
        do {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            
            ejecutarOpcion(opcion, gimnasio, scanner);
            
        } while (opcion != 9);
        
        System.out.println("¡Gracias por usar el sistema!");
        scanner.close();
    }
    
    public static void mostrarMenu() {
        System.out.println("menu");
        System.out.println("1. registrar nuevo miembro");
        System.out.println("2. registrar nuevo entrenador");
        System.out.println("3. crear nueva rutina");
        System.out.println("4. asignar entrenador a miembro");
        System.out.println("5. asignar rutina a miembro");
        System.out.println("6. mostrar rutina mas practicada");
        System.out.println("7. mostrar numero de rutinas activas");
        System.out.println("8. mostrar entrenador con más alumnos");
        System.out.println("9. salir");
    }
    
    public static void ejecutarOpcion(int opcion, Gimnasio gimnasio, Scanner scanner) {
        switch (opcion) {
            case 1:
                registrarMiembro(gimnasio, scanner);
                break;
            case 2:
                registrarEntrenador(gimnasio, scanner);
                break;
            case 3:
                crearRutina(gimnasio, scanner);
                break;
            case 4:
                asignarEntrenador(gimnasio, scanner);
                break;
            case 5:
                asignarRutina(gimnasio, scanner);
                break;
            case 6:
                mostrarRutinaMasPracticada(gimnasio);
                break;
            case 7:
                mostrarRutinasActivas(gimnasio);
                break;
            case 8:
                mostrarEntrenadorConMasAlumnos(gimnasio);
                break;
            default:
                System.out.println("opcion no valida :(");
        }
    }
    
    private static void registrarMiembro(Gimnasio gimnasio, Scanner scanner) {
        System.out.println("registrar a un miembro");
        System.out.print("ingrese el nombre del miembro ");
        String nombre = scanner.nextLine();
        
        System.out.print("ingrese el tipo de membresia (básica/premium/vip): ");
        String tipoMembresia = scanner.nextLine();
        
        gimnasio.registrarMiembro(nombre, tipoMembresia);
        System.out.println("registrado :)");
    }
    
    private static void registrarEntrenador(Gimnasio gimnasio, Scanner scanner) {
        System.out.println("registrar a un entrenador");
        System.out.print("ingrese el nombre del entrenador: ");
        String nombre = scanner.nextLine();
        
        System.out.print("ingrese la especialidad (cardio/pesas): ");
        String especialidad = scanner.nextLine();
        
        gimnasio.registrarEntrenador(nombre, especialidad);
        System.out.println("entrenador registrado");
    }
    
    private static void crearRutina(Gimnasio gimnasio, Scanner scanner) {
        System.out.println("nueva rutina");
        System.out.print("ingrese el nombre de la rutina: ");
        String nombre = scanner.nextLine();
        
        System.out.print("ingrese la descripción de la rutina: ");
        String descripcion = scanner.nextLine();
        
        gimnasio.crearRutina(nombre, descripcion);
        System.out.println("rutina creada");
    }
    
    private static void asignarEntrenador(Gimnasio gimnasio, Scanner scanner) {
        System.out.println("asignar entrenador a miembro");
        
        // Mostrar miembros disponibles
        gimnasio.mostrarMiembros();
        System.out.print("ingrese el id del miembro: ");
        int idMiembro = scanner.nextInt();
        
        // Mostrar entrenadores disponibles
        gimnasio.mostrarEntrenadores();
        System.out.print("ingrese el id del entrenador: ");
        int idEntrenador = scanner.nextInt();
        
        if (gimnasio.asignarEntrenador(idMiembro, idEntrenador)) {
            System.out.println("entrenasdor asignado :)");
        } else {
            System.out.println("error :,(");
        }
    }
    
    private static void asignarRutina(Gimnasio gimnasio, Scanner scanner) {
        System.out.println("rutina a miembro");
        
        // Mostrar miembros disponibles
        gimnasio.mostrarMiembros();
        System.out.print("Ingrese el id del miembro: ");
        int idMiembro = scanner.nextInt();
        
        // Mostrar rutinas disponibles
        gimnasio.mostrarRutinas();
        System.out.print("Ingrese el id de la rutina: ");
        int idRutina = scanner.nextInt();
        
        if (gimnasio.asignarRutina(idMiembro, idRutina)) {
            System.out.println("rutina asignada");
        } else {
            System.out.println("error");
        }
    }
    
    private static void mostrarRutinaMasPracticada(Gimnasio gimnasio) {
        System.out.println("rutina mas practicada");
        Rutina rutina = gimnasio.getRutinaMasPracticada();
        
        if (rutina != null) {
            System.out.println("la rutina más practicada es:");
            System.out.println(rutina.toString());
        } else {
            System.out.println("mo hay rutinas registradas");
        }
    }
    
    private static void mostrarRutinasActivas(Gimnasio gimnasio) {
        System.out.println("numero de rutinas activas");
        int cantidad = gimnasio.contarRutinasActivas();
        System.out.println("Número total de rutinas activas: " + cantidad);
    }
    
    private static void mostrarEntrenadorConMasAlumnos(Gimnasio gimnasio) {
        System.out.println("entrenador con mas alumnos");
        Entrenador entrenador = gimnasio.getEntrenadorConMasAlumnos();
        
        if (entrenador != null) {
            System.out.println("entrenador con más alumnos es:");
            System.out.println(entrenador.toString());
        } else {
            System.out.println("no hay entrenadores registrados");
        }
    }
}