
package Abstractas.Figuras;

public abstract class Figura {

    protected String color;

    public Figura(String color) {
        this.color = color;
    }

    public abstract float calcularArea();
    public abstract float calcularPerimetro();

    @Override
    public String toString() {
        return "Color= " + color;
    }
}