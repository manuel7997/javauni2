import java.util.ArrayList;

public class Universidad {
    private String nombre;
    private String direccion;
    private ArrayList<MiembroUniversidad> miembros;

    public Universidad(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.miembros = new ArrayList<>();
    }

    public void agregarMiembro(MiembroUniversidad m) {
        miembros.add(m);
    }

    public void listarMiembros() {
        for (MiembroUniversidad m : miembros)
            System.out.println(m.obtenerInformacionCompleta());
    }

    // Recursivo para contar estudiantes
    public static int contarEstudiantesRecursivo(Estudiante[] arr, String carrera, int i) {
        if (i == arr.length) return 0;
        return (arr[i].getCarrera().equalsIgnoreCase(carrera) ? 1 : 0)
                + contarEstudiantesRecursivo(arr, carrera, i + 1);
    }

    // Ordenamiento por apellido (Selection Sort)
    public static Estudiante[] ordenarEstudiantesPorApellido(Estudiante[] est) {
        int n = est.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (est[j].getApellido().compareTo(est[min].getApellido()) < 0)
                    min = j;
            }
            if (min != i) {
                Estudiante temp = est[i];
                est[i] = est[min];
                est[min] = temp;
            }
        }
        return est;
    }

    // Búsqueda binaria
    public static int busquedaBinariaEstudiantes(Estudiante[] est, String apellido) {
        int inicio = 0, fin = est.length - 1;

        while (inicio <= fin) {
            int mid = (inicio + fin) / 2;

            int cmp = apellido.compareTo(est[mid].getApellido());

            if (cmp == 0) return mid;
            if (cmp < 0) fin = mid - 1;
            else inicio = mid + 1;
        }
        return -1;
    }
}
