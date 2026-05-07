
package Abstractas.Figuras;

public class Circulo extends Figura {

    private float radio;

    public Circulo(String color, float radio) {
        super(color);
        this.radio = radio;
    }

    @Override
    public float calcularArea() {
        return (float) (Math.PI * Math.pow(radio, 2));
    }

    @Override
    public float calcularPerimetro() {
        return (float) (2 * Math.PI * radio);
    }

    @Override
    public String toString() {
        return super.toString() +
                " Circulo [" +
                "Radio= " + radio +
                ", Área= " + calcularArea() +
                ", Perímetro= " + calcularPerimetro() +
                ']';
    }
}