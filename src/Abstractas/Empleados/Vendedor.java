package Abstractas.Empleados;

public class Vendedor extends Empleado {

    private double precioAuto;
    private int autosVendidos;

    private final double SALARIO_MINIMO = 2500;

    public Vendedor(String rfc, String nombre,
                    String puesto, int edad,
                    double precioAuto,
                    int autosVendidos) {

        super(rfc, nombre, puesto, edad);

        this.precioAuto = precioAuto;
        this.autosVendidos = autosVendidos;
    }

    @Override
    public double calcularSueldoQuincenal() {

        return SALARIO_MINIMO +
                (precioAuto * autosVendidos * 0.02);
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nSueldo Quincenal: $" + calcularSueldoQuincenal();
    }
}