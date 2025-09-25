package escuela;

import java.util.ArrayList;

public class Curso {
    private String nombreCurso;
    private Profesor profesor;
    private ArrayList<Estudiante> estudiantes;

    public Curso() {
        this.nombreCurso = "";

        this.estudiantes = new ArrayList<>();

    }

    public Curso(String nombreCurso, Profesor profesor) {
        setNombreCurso(nombreCurso);
        setProfesor(profesor);
        this.estudiantes = new ArrayList<>();
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public void setNombreCurso(String nombreCurso) {
        if (nombreCurso != null && !nombreCurso.trim().isEmpty()) {
            this.nombreCurso = nombreCurso;
        } else {
            System.out.println("el nombre del curso debe contener algo");
        }
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        if (profesor != null) {
            this.profesor = profesor;
        } else {
            System.out.println("el profesor dede contener algo");
        }
    }

    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public void mostrarEstudiantes() {
        if (estudiantes.isEmpty()) {
            System.out.println("no hay estudiantes");
        } else {
            System.out.println("lista de estudiantes");
            for (Estudiante estudiante : estudiantes) {
                estudiante.mostrarInformacion();
            }
        }
    }

    public void mostrarInformacion() {
        System.out.println("Curso: " + nombreCurso);
        if (profesor != null) {
            profesor.mostrarInformacion();
        }
        mostrarEstudiantes();
    }
}
