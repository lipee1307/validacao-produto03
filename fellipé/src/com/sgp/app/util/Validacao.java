public class Validacao {

    public static boolean nomeValido(String nome) {
        return nome != null && !nome.isEmpty();
    }

    public static boolean precoValido(double preco) {
        return preco > 0;
    }

    public static boolean dataValida(String data) {
        return data != null && !data.isEmpty();
    }
}