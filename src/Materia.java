public class Materia {
    private String nombre;
    private String codigo;
    private int creditos;
    private double calificacion;
    private Profesor profesor;

    public Materia(String nombre, String codigo, int creditos, double calificacion) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.creditos = creditos;
        this.calificacion = calificacion;
    }

    public void setProfesor(Profesor p) { this.profesor = p; }
    public Profesor getProfesor() { return profesor; }

    public String getNombre() { return nombre; }
    public double getCalificacion() { return calificacion; }

    @Override
    public String toString() {
        return nombre + " (" + codigo + ")";
    }
}

