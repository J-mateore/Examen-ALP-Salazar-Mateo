import java.util.ArrayList;
import java.util.List;

public class GestionAcademica {
    private List<Estudiante> estudiantes;

    public GestionAcademica() {
        this.estudiantes = new ArrayList<>(GestorArchivos.cargar());
        System.out.println("Registros recuperados: " + estudiantes.size());
    }

    public boolean existeCodigo(String codigo) {
        for (Estudiante e : estudiantes) {
            if (e.getCodigo().equalsIgnoreCase(codigo)) return true;
        }
        return false;
    }

    public boolean registrar(Estudiante nuevo) {
        if (existeCodigo(nuevo.getCodigo())) return false;
        estudiantes.add(nuevo);
        return true;
    }

    public void listar() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        for (Estudiante e : estudiantes) {
            System.out.println(e);
        }
    }

    public Estudiante buscar(String codigo) {
        for (Estudiante e : estudiantes) {
            if (e.getCodigo().equalsIgnoreCase(codigo)) return e;
        }
        return null;
    }

    public void generarReporte() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados. No se puede generar el reporte.");
            return;
        }

        double suma = 0;
        int aprobados = 0, supletorio = 0, reprobados = 0;
        Estudiante mejor = estudiantes.get(0);

        for (Estudiante e : estudiantes) {
            double prom = e.calcularPromedio();
            suma += prom;
            if (prom > mejor.calcularPromedio()) mejor = e;

            String estado = e.obtenerEstado();
            if (estado.equals("APROBADO")) aprobados++;
            else if (estado.equals("SUPLETORIO")) supletorio++;
            else reprobados++;
        }

        System.out.printf("Total estudiantes : %d%n", estudiantes.size());
        System.out.printf("Promedio general  : %.2f%n", suma / estudiantes.size());
        System.out.printf("Aprobados         : %d%n", aprobados);
        System.out.printf("Supletorio        : %d%n", supletorio);
        System.out.printf("Reprobados        : %d%n", reprobados);
        System.out.printf("Mejor promedio    : %s (%.2f)%n", mejor.getNombre(), mejor.calcularPromedio());
    }

    public void guardarDatos() {
        GestorArchivos.guardar(estudiantes);
    }
}