import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        GestionAcademica gestion = new GestionAcademica();
        int opcion;

        do {
            System.out.println("\n========================================");
            System.out.println(" SISTEMA AULALOGIC");
            System.out.println("========================================");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Listar estudiantes");
            System.out.println("3. Buscar estudiante");
            System.out.println("4. Generar reporte academico");
            System.out.println("5. Guardar registros");
            System.out.println("6. Salir");
            System.out.println("========================================");
            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1 -> registrarEstudiante(gestion);
                case 2 -> {
                    System.out.println("\n--- LISTADO DE ESTUDIANTES ---");
                    gestion.listar();
                }
                case 3 -> buscarEstudiante(gestion);
                case 4 -> {
                    System.out.println("\n--- REPORTE ACADEMICO ---");
                    gestion.generarReporte();
                }
                case 5 -> gestion.guardarDatos();
                case 6 -> {
                    gestion.guardarDatos();
                    System.out.println("Saliendo del sistema...");
                }
                default -> System.out.println("Opcion no valida.");
            }
        } while (opcion != 6);
    }

    private static void registrarEstudiante(GestionAcademica gestion) {
        System.out.println("\n--- REGISTRAR ESTUDIANTE ---");
        System.out.print("Codigo: ");
        String codigo = sc.nextLine().trim();
        if (codigo.isEmpty() || gestion.existeCodigo(codigo)) {
            System.out.println("Codigo vacio o ya registrado.");
            return;
        }

        System.out.print("Nombre completo: ");
        String nombre = sc.nextLine().trim();
        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacio.");
            return;
        }

        double n1 = leerNota("Calificacion 1 (0 a 20): ");
        double n2 = leerNota("Calificacion 2 (0 a 20): ");
        double n3 = leerNota("Calificacion 3 (0 a 20): ");

        gestion.registrar(new Estudiante(codigo, nombre, n1, n2, n3));
        System.out.println("Estudiante registrado correctamente.");
    }

    private static void buscarEstudiante(GestionAcademica gestion) {
        System.out.println("\n--- BUSCAR ESTUDIANTE ---");
        System.out.print("Ingrese codigo: ");
        Estudiante e = gestion.buscar(sc.nextLine().trim());
        System.out.println(e != null ? e : "Estudiante no encontrado.");
    }

    private static int leerEntero(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private static double leerNota(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                double n = Double.parseDouble(sc.nextLine().trim().replace(",", "."));
                if (n >= 0 && n <= 20) return n;
                System.out.println("La nota debe estar entre 0 y 20.");
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un valor numerico valido.");
            }
        }
    }
}