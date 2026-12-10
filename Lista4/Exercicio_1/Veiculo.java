public abstract class Veiculo {
    private final String marca;
    private final String modelo;
    private final int ano;

    protected Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public abstract double calcularCustoViagem(int distancia);

    protected void validarDistancia(int distancia) {
        if (distancia < 0) {
            throw new IllegalArgumentException("A distância deve ser zero ou positiva.");
        }
    }

    @Override
    public String toString() {
        return marca + " " + modelo + " (" + ano + ")";
    }
}