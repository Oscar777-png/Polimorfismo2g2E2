
package Abstractas.Figuras;

public class Rectangulo extends Figura {

    private float base;
    private float altura;

    public Rectangulo(String color, float base, float altura) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public float calcularArea() {
        return base * altura;
    }

    @Override
    public float calcularPerimetro() {
        return 2 * (base + altura);
    }

    @Override
    public String toString() {
        return super.toString() +
                " Rectangulo [" +
                "Base= " + base +
                ", Altura= " + altura +
                ", Área= " + calcularArea() +
                ", Perímetro= " + calcularPerimetro() +
                ']';
    }
}