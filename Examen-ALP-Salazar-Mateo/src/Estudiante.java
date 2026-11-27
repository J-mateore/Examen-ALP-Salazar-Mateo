public class Estudiante {
    private String codigo;
    private String nombre;
    private double nota1;
    private double nota2;
    private double nota3;

    public Estudiante(String codigo, String nombre, double nota1, double nota2, double nota3) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getNota1() { return nota1; }
    public double getNota2() { return nota2; }
    public double getNota3() { return nota3; }

    public double calcularPromedio() {
        return (nota1 + nota2 + nota3) / 3.0;
    }

    public String obtenerEstado() {
        double prom = calcularPromedio();
        if (prom >= 14.0) return "APROBADO";
        if (prom >= 10.0) return "SUPLETORIO";
        return "REPROBADO";
    }

    public String aLineaArchivo() {
        return codigo + ";" + nombre + ";" + nota1 + ";" + nota2 + ";" + nota3;
    }

    @Override
    public String toString() {
        return String.format("%-8s | %-22s | N1: %5.2f | N2: %5.2f | N3: %5.2f | Prom: %5.2f | %s",
                codigo, nombre, nota1, nota2, nota3, calcularPromedio(), obtenerEstado());
    }
}