/*
 * Exercício 07
 *
 * Crie um jogo de adivinhação para descobrir quantos soldados os 300
 * espartanos irão enfrentar. O usuário deve digitar um palpite. Se o
 * palpite for menor que 300.000, Leônidas deve dizer “Um pouco mais!”. Se
 * for maior, deve dizer “Um pouco menos!”. O jogo termina quando o usuário
 * acerta.
 */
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