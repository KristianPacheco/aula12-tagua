public class ProdutoAlimenticio extends Produto {
    private String prazoValidade;

    @Override
    public String exibirInformacoes() {
        return super.exibirInformacoes() + " - Validade: " + prazoValidade;
    }
    //TODO - Sobrescrever o método para cálculo de preço

    public String getPrazoValidade() {
        return prazoValidade;
    }

    public void setPrazoValidade(String prazoValidade) {
        this.prazoValidade = prazoValidade;
    }
}
