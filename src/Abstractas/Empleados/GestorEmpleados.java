package Abstractas.Empleados;

import EntradaSalida.JOption1;
import java.util.ArrayList;

public class GestorEmpleados {

    private ArrayList<Empleado> empleados;

    public GestorEmpleados() {
        empleados = new ArrayList<>();
    }

    public boolean arrayVacio() {
        return empleados.isEmpty();
    }

    public void agregarEmpleado(Empleado emp) {
        empleados.add(emp);
    }

    // ADMINISTRATIVO
    public void crearAdministrativo() {

        Administrativo admin = new Administrativo(
                JOption1.lecturaString("RFC:"),
                JOption1.lecturaString("Nombre:"),
                JOption1.puestoAdministrativo(),
                JOption1.lecturaInt("Edad:"),
                JOption1.lecturaDouble("Sueldo mensual:")
        );

        agregarEmpleado(admin);
    }

    // MECANICO
    public void crearMecanico() {

        Mecanico mec = new Mecanico(
                JOption1.lecturaString("RFC:"),
                JOption1.lecturaString("Nombre:"),
                JOption1.puestoMecanico(),
                JOption1.lecturaInt("Edad:"),
                JOption1.lecturaDouble("Precio del trabajo:"),
                JOption1.lecturaInt("Trabajos realizados:")
        );

        agregarEmpleado(mec);
    }

    // VENDEDOR
    public void crearVendedor() {

        Vendedor ven = new Vendedor(
                JOption1.lecturaString("RFC:"),
                JOption1.lecturaString("Nombre:"),
                JOption1.puestoVendedor(),
                JOption1.lecturaInt("Edad:"),
                JOption1.lecturaDouble("Precio del auto:"),
                JOption1.lecturaInt("Autos vendidos:")
        );

        agregarEmpleado(ven);
    }

    public String consultaGeneral() {

        String resultado = "===== EMPLEADOS =====\n\n";

        for (Empleado emp : empleados) {
            resultado += emp.toString();
            resultado += "\n-------------------\n";
        }

        return resultado;
    }
}