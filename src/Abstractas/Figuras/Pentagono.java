
package Abstractas.Figuras;

public class Pentagono extends Figura {

    private float apotema;
    private float lado;

    public Pentagono(String color, float apotema, float lado) {
        super(color);
        this.apotema = apotema;
        this.lado = lado;
    }

    @Override
    public float calcularArea() {
        return (calcularPerimetro() * apotema) / 2;
    }

    @Override
    public float calcularPerimetro() {
        return lado * 5;
    }

    @Override
    public String toString() {
        return super.toString() +
                " Pentagono [" +
                "Apotema= " + apotema +
                ", Lado= " + lado +
                ", Área= " + calcularArea() +
                ", Perímetro= " + calcularPerimetro() +
                ']';
    }
}