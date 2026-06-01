public class Solo {
    // Atributos (as características do solo)
    private double umidade;
    private String localizacao; // Ex: "Talhão A1", "Estufa 2"

    // Construtor: É a função que "nasce" o objeto Solo na memória
    public Solo(double umidade, String localizacao) {
        this.umidade = umidade;
        this.localizacao = localizacao;
    }

    // Funções "Getters" e "Setters" (Servem para pegar ou alterar os dados com segurança)
    public double getUmidade() {
        return umidade;
    }

    public String getLocalizacao() {
        return localizacao;
    }
}
