
package Test;

import Abstractas.Figuras.GestorFigura;
import EntradaSalida.JOption1;

public class TestFiguras {

    public static void main(String[] args) {
        menuFiguras();
    }

    public static void menuFiguras() {

        GestorFigura gestor = new GestorFigura();

        String menu =
                "Circulo,Rectangulo,Cuadrado,Rombo,Trapecio,Pentagono,Consulta,Salir";

        byte op;

        do {

            op = JOption1.botonOpciones(
                    "Selecciona una opción",
                    "MENÚ FIGURAS",
                    menu
            );

            switch (op) {

                case 0:
                    gestor.crearCirculo();
                    break;

                case 1:
                    gestor.crearRectangulo();
                    break;

                case 2:
                    gestor.crearCuadrado();
                    break;

                case 3:
                    gestor.crearRombo();
                    break;

                case 4:
                    gestor.crearTrapecio();
                    break;

                case 5:
                    gestor.crearPentagono();
                    break;

                case 6:

                    if (gestor.arrayVacio()) {
                        JOption1.mostrarError("No hay figuras registradas");
                    } else {
                        JOption1.verDatos(
                                "CONSULTA GENERAL",
                                gestor.consultaGeneral()
                        );
                    }

                    break;
            }

        } while (op != 7);
    }
}