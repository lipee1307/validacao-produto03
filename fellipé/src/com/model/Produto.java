public class Produto {
    private int id;
    private String nome;
    private double preco;
    private String validade;

    // Construtor padrão
    public Produto() {
        this.id = 0;
        this.nome = "Sem nome";
        this.preco = 1.0;
        this.validade = "00/00/0000";
    }

    // Construtor parametrizado
    public Produto(int id, String nome, double preco, String validade) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.validade = validade;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public String getValidade() {
        return validade;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setValidade(String validade) {
        this.validade = validade;
    }

    // Método específico 1
    public double desconto(double p) {
        if (!Validacao.descontoValido(p)) {
            throw new IllegalArgumentException("Percentual deve estar entre 0 e 100");
        }
        return preco - (preco * p / 100);
    }

    // Método específico 2
    public String status() {
        if (validade.equals("00/00/0000")) {
            return "Sem validade";
        }
        return "OK";
    }

    // toString
    public String toString() {
        return id + " - " + nome + " - R$" + preco + " - " + validade + " - " + status();
    }
}
