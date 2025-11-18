import java.util.ArrayList;

public class Estudiante extends Persona implements MiembroUniversidad {
    private String carrera;
    private double promedio;
    private ArrayList<Materia> materias;

    public Estudiante(String nombre, String apellido, int edad, String documento, String carrera) {
        super(nombre, apellido, edad, documento);
        this.carrera = carrera;
        this.materias = new ArrayList<>();
    }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public double getPromedio() { return promedio; }

    public void agregarMateria(Materia m) {
        materias.add(m);
        calcularPromedioIterativo();
    }

    public double calcularPromedioIterativo() {
        if (materias.isEmpty()) return 0;
        double suma = 0;
        for (Materia m : materias) suma += m.getCalificacion();
        this.promedio = suma / materias.size();
        return promedio;
    }

    public static double calcularPromedioRecursivo(Materia[] materias, int indice) {
        if (indice == materias.length) return 0;
        return materias[indice].getCalificacion() + calcularPromedioRecursivo(materias, indice + 1);
    }

    @Override
    public String obtenerRol() { return "Estudiante"; }

    @Override
    public String obtenerInformacionCompleta() {
        return toString() + " - Carrera: " + carrera + " - Promedio: " + promedio;
    }

    @Override
    public String toString() {
        return super.toString() + " - Estudiante de " + carrera;
    }
}
