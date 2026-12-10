public class JogoAdivinhacao {
    private final int resposta;

    public JogoAdivinhacao(int resposta) {
        this.resposta = resposta;
    }

    public boolean acertou(int palpite) {
        return palpite == resposta;
    }

    public String dica(int palpite) {
        if (palpite < resposta) {
            return "Um pouco mais!";
        }
        return "Um pouco menos!";
    }
}