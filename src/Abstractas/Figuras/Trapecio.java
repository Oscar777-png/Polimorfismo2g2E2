
package Abstractas.Figuras;

public class Trapecio extends Figura {

    private float baseMayor;
    private float baseMenor;
    private float altura;
    private float lado;

    public Trapecio(String color, float baseMayor, float baseMenor,
                    float altura, float lado) {

        super(color);

        this.baseMayor = baseMayor;
        this.baseMenor = baseMenor;
        this.altura = altura;
        this.lado = lado;
    }

    @Override
    public float calcularArea() {
        return ((baseMayor + baseMenor) * altura) / 2;
    }

    @Override
    public float calcularPerimetro() {
        return baseMayor + baseMenor + (lado * 2);
    }

    @Override
    public String toString() {
        return super.toString() +
                " Trapecio [" +
                "Base Mayor= " + baseMayor +
                ", Base Menor= " + baseMenor +
                ", Altura= " + altura +
                ", Lado= " + lado +
                ", Área= " + calcularArea() +
                ", Perímetro= " + calcularPerimetro() +
                ']';
    }
}