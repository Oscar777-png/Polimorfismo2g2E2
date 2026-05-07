
package Abstractas.Figuras;

public class Cuadrado extends Figura {

    private float lado;

    public Cuadrado(String color, float lado) {
        super(color);
        this.lado = lado;
    }

    @Override
    public float calcularArea() {
        return lado * lado;
    }

    @Override
    public float calcularPerimetro() {
        return lado * 4;
    }

    @Override
    public String toString() {
        return super.toString() +
                " Cuadrado [" +
                "Lado= " + lado +
                ", Área= " + calcularArea() +
                ", Perímetro= " + calcularPerimetro() +
                ']';
    }
}