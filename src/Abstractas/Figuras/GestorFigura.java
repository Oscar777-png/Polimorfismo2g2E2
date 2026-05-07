
package Abstractas.Figuras;

import EntradaSalida.JOption1;
import java.util.ArrayList;

public class GestorFigura {

    private ArrayList<Figura> figuras;

    public GestorFigura() {
        figuras = new ArrayList<>();
    }

    public boolean arrayVacio() {
        return figuras.isEmpty();
    }

    public void agregarObjetos(Figura fig) {
        figuras.add(fig);
    }

    public void crearCirculo() {

        Circulo cir = new Circulo(
                JOption1.seleccionarColor(),
                JOption1.lecturaFloat("Radio:")
        );

        agregarObjetos(cir);
    }

    public void crearRectangulo() {

        Rectangulo rec = new Rectangulo(
                JOption1.seleccionarColor(),
                JOption1.lecturaFloat("Base:"),
                JOption1.lecturaFloat("Altura:")
        );

        agregarObjetos(rec);
    }

    public void crearCuadrado() {

        Cuadrado cuad = new Cuadrado(
                JOption1.seleccionarColor(),
                JOption1.lecturaFloat("Lado:")
        );

        agregarObjetos(cuad);
    }

    public void crearRombo() {

        Rombo romb = new Rombo(
                JOption1.seleccionarColor(),
                JOption1.lecturaFloat("Diagonal mayor:"),
                JOption1.lecturaFloat("Diagonal menor:"),
                JOption1.lecturaFloat("Lado:")
        );

        agregarObjetos(romb);
    }

    public void crearTrapecio() {

        Trapecio trap = new Trapecio(
                JOption1.seleccionarColor(),
                JOption1.lecturaFloat("Base mayor:"),
                JOption1.lecturaFloat("Base menor:"),
                JOption1.lecturaFloat("Altura:"),
                JOption1.lecturaFloat("Lado:")
        );

        agregarObjetos(trap);
    }

    public void crearPentagono() {

        Pentagono pent = new Pentagono(
                JOption1.seleccionarColor(),
                JOption1.lecturaFloat("Apotema:"),
                JOption1.lecturaFloat("Lado:")
        );

        agregarObjetos(pent);
    }

    public String consultaGeneral() {

        String resultado = "========== FIGURAS ==========\n\n";

        for (Figura fig : figuras) {
            resultado += fig.toString() + "\n\n";
        }

        return resultado;
    }
}