public class DividirString {
    public String primeiraMetade(String texto) {
        int metade = texto.length() / 2;
        return texto.substring(0, metade);
    }
}
