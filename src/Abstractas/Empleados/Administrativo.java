package Abstractas.Empleados;

public class Administrativo extends Empleado {

    private double sueldoMensual;

    public Administrativo(String rfc, String nombre,
                          String puesto, int edad,
                          double sueldoMensual) {

        super(rfc, nombre, puesto, edad);
        this.sueldoMensual = sueldoMensual;
    }

    @Override
    public double calcularSueldoQuincenal() {
        return sueldoMensual / 2;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nSueldo Quincenal: $" + calcularSueldoQuincenal();
    }
}