package Test;

import Abstractas.Empleados.GestorEmpleados;
import EntradaSalida.JOption1;

public class TestEmpleados {

    public static void main(String[] args) {
        menu();
    }

    public static void menu() {

        GestorEmpleados gestor = new GestorEmpleados();

        String menu =
                "Administrativo,Mecanico,Vendedor,Consulta,Salir";

        byte op;

        do {

            op = JOption1.botonOpciones(
                    "Selecciona una opción",
                    "EMPLEADOS",
                    menu
            );

            switch (op) {

                case 0:
                    gestor.crearAdministrativo();
                    break;

                case 1:
                    gestor.crearMecanico();
                    break;

                case 2:
                    gestor.crearVendedor();
                    break;

                case 3:

                    if (gestor.arrayVacio()) {
                        JOption1.mostrarError("No hay empleados");
                    } else {
                        JOption1.verDatos(
                                "CONSULTA",
                                gestor.consultaGeneral()
                        );
                    }

                    break;
            }

        } while (op != 4);
    }
}