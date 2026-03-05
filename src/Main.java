public class Main {
    public static void main(String[] args) {
        Profesor prof1 = new Profesor("Ana");
        Profesor prof2 = new Profesor("Carlos");

        Depto dep = new Depto ("Matemáticas");
        dep.agregarProfesor(prof1);
        dep.agregarProfesor(prof2);

        dep.mostrarInfo();
    }
}