package exercicio02;

public final class Circulo {
    private double raio;
    private final double x;
    private final double y;

    public Circulo(double raio) {
        this(0, 0, raio);
    }

    public Circulo(double x, double y, double raio) {
        if (!Double.isFinite(x) || !Double.isFinite(y)) {
            throw new IllegalArgumentException("As coordenadas devem ser finitas.");
        }
        this.x = x;
        this.y = y;
        definirRaio(raio);
    }

    public void definirRaio(double novoRaio) {
        if (!Double.isFinite(novoRaio) || novoRaio <= 0) {
            throw new IllegalArgumentException("O raio deve ser positivo e finito.");
        }
        raio = novoRaio;
    }

    public double calcularArea() {
        return Math.PI * raio * raio;
    }

    public double calcularCircunferencia() {
        return Math.PI * calcularDiametro();
    }

    public double calcularDiametro() {
        return 2 * raio;
    }

    public boolean temMesmoRaio(Circulo outro) {
        return outro != null && raio == outro.raio;
    }

    public double calcularAreaSombreada(Circulo outro) {
        if (outro == null || x != outro.x || y != outro.y) {
            throw new IllegalArgumentException("Os círculos devem ter o mesmo centro.");
        }
        if (temMesmoRaio(outro)) {
            throw new IllegalArgumentException("Os círculos devem ter raios diferentes.");
        }
        return Math.abs(calcularArea() - outro.calcularArea());
    }

    @Override
    public String toString() {
        return String.format("Centro: (%.2f, %.2f) | Raio: %.2f | Área: %.2f | Circunferência: %.2f",
                             x, y, raio, calcularArea(), calcularCircunferencia());
    }
}