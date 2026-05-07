package Abstractas.Empleados;

public abstract class Empleado {

    protected String rfc;
    protected String nombre;
    protected String puesto;
    protected int edad;

    public Empleado(String rfc, String nombre, String puesto, int edad) {
        this.rfc = rfc;
        this.nombre = nombre;
        this.puesto = puesto;
        this.edad = edad;
    }

    // MÉTODO ABSTRACTO
    public abstract double calcularSueldoQuincenal();

    @Override
    public String toString() {
        return "\nRFC: " + rfc +
                "\nNombre: " + nombre +
                "\nPuesto: " + puesto +
                "\nEdad: " + edad;
    }
}