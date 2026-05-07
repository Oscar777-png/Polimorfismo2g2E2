
package Abstractas.Figuras;

public class Rombo extends Figura {

    private float diagonalMayor;
    private float diagonalMenor;
    private float lado;

    public Rombo(String color, float diagonalMayor, float diagonalMenor, float lado) {
        super(color);
        this.diagonalMayor = diagonalMayor;
        this.diagonalMenor = diagonalMenor;
        this.lado = lado;
    }

    @Override
    public float calcularArea() {
        return (diagonalMayor * diagonalMenor) / 2;
    }

    @Override
    public float calcularPerimetro() {
        return lado * 4;
    }

    @Override
    public String toString() {
        return super.toString() +
                " Rombo [" +
                "Diagonal Mayor= " + diagonalMayor +
                ", Diagonal Menor= " + diagonalMenor +
                ", Lado= " + lado +
                ", Área= " + calcularArea() +
                ", Perímetro= " + calcularPerimetro() +
                ']';
    }
}