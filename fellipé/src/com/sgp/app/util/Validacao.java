import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Validacao {

    private static final int NOME_MAX_LENGTH = 100;

    public static boolean nomeValido(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }
        if (nome.length() > NOME_MAX_LENGTH) {
            return false;
        }
        return nome.matches("[a-zA-ZÀ-ÿ\\s]+");
    }

    public static boolean precoValido(double preco) {
        return preco > 0;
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

    public static boolean descontoValido(double percentual) {
        return percentual >= 0 && percentual <= 100;
    }
}
