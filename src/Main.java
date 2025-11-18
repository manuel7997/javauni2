public class Main {
    public static void main(String[] args) {

        Universidad univ = new Universidad("UTN", "Buenos Aires");
        Carrera carrera = new Carrera("Ingeniería en Sistemas");

        Profesor prof = new Profesor("Laura", "Martinez", 45, "30222111", "Programación", 20);

        Materia m1 = new Materia("Programación I", "PRG1", 6, 9);
        Materia m2 = new Materia("Matemática", "MAT1", 8, 7);

        m1.setProfesor(prof);
        prof.asignarMateria(m1);

        Estudiante e1 = new Estudiante("Manuel", "Ciriza", 22, "44531108", "Programacion");
        Estudiante e2 = new Estudiante("Agustín", "Perez", 22, "44111444", "Ingeniería");

        e1.agregarMateria(m1);
        e1.agregarMateria(m2);

        carrera.agregarEstudiante(e1);
        carrera.agregarEstudiante(e2);

        univ.agregarMiembro(e1);
        univ.agregarMiembro(e2);
        univ.agregarMiembro(prof);

        System.out.println(" Listado polimórfico ");
        univ.listarMiembros();

        System.out.println("\n Promedio de Manuel ");
        System.out.println(e1.getPromedio());

        System.out.println("\n Alumnos por apellido ordenados ");
        Estudiante[] arr = {e1, e2};
        Universidad.ordenarEstudiantesPorApellido(arr);

        for (Estudiante e : arr)
            System.out.println(e);

        System.out.println("\n Búsqueda binaria de Perez ");
        int pos = Universidad.busquedaBinariaEstudiantes(arr, "Perez");
        System.out.println("Posición: " + pos);
    }
}

