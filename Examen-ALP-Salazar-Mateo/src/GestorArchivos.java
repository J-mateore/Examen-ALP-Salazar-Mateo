import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestorArchivos {
    private static final String RUTA = "datos/estudiantes.txt";

    public static List<Estudiante> cargar() {
        List<Estudiante> lista = new ArrayList<>();
        File archivo = new File(RUTA);

        if (!archivo.exists()) {
            System.out.println("No existe el archivo " + RUTA + ". Se inicia sin registros.");
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] p = linea.split(";");
                if (p.length == 5) {
                    lista.add(new Estudiante(
                            p[0].trim(),
                            p[1].trim(),
                            Double.parseDouble(p[2].trim()),
                            Double.parseDouble(p[3].trim()),
                            Double.parseDouble(p[4].trim())
                    ));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al leer " + RUTA + ": " + e.getMessage());
        }
        return lista;
    }

    public static void guardar(List<Estudiante> lista) {
        File carpeta = new File("datos");
        if (!carpeta.exists()) carpeta.mkdirs();

        try (PrintWriter pw = new PrintWriter(new FileWriter(RUTA))) {
            for (Estudiante e : lista) {
                pw.println(e.aLineaArchivo());
            }
            System.out.println("Registros guardados correctamente en " + RUTA);
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }
}