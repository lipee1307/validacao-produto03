import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Validacao {

    private static final int MAX_NOME_LENGTH = 100;
    private static final double MAX_PRECO = 1_000_000.0;

    public static boolean nomeValido(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }
        if (nome.length() > MAX_NOME_LENGTH) {
            return false;
        }
        for (char c : nome.toCharArray()) {
            if (Character.isISOControl(c)) {
                return false;
            }
        }
        return true;
    }

    public static boolean precoValido(double preco) {
        return preco > 0 && preco <= MAX_PRECO;
    }

    public static boolean dataValida(String data) {
        if (data == null || data.trim().isEmpty()) {
            return false;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        try {
            sdf.parse(data);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }
}
