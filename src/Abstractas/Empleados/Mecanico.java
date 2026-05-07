package Abstractas.Empleados;

public class Mecanico extends Empleado {

    private double precioTrabajo;
    private int trabRealizados;

    private final double SALARIO_MINIMO = 3000;

    public Mecanico(String rfc, String nombre,
                    String puesto, int edad,
                    double precioTrabajo,
                    int trabRealizados) {

        super(rfc, nombre, puesto, edad);

        this.precioTrabajo = precioTrabajo;
        this.trabRealizados = trabRealizados;
    }

    @Override
    public double calcularSueldoQuincenal() {

        return SALARIO_MINIMO +
                (precioTrabajo * trabRealizados * 0.04);
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nSueldo Quincenal: $" + calcularSueldoQuincenal();
    }
}