import java.util.*;
public class Depto {
    private String nombre;
    private List<Profesor> profesores;

    public Depto(String nombre) {
        this.nombre = nombre;
        this.profesores = new ArrayList<>();
    }

    public void agregarProfesor(Profesor profesor) {
        profesores.add(profesor);
    }

    public void mostrarInfo() {
        System.out.println("Departamento: " + nombre);
        for (Profesor profesor : profesores) {
            System.out.println("Profesor: " + profesor.getNombre());
        }
    }
}

