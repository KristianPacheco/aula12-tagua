public class ProdutoEletronico extends Produto{
    private String garantia;

    public String getGarantia() {
        return garantia;
    }

    public void setGarantia(String garantia) {
        this.garantia = garantia;
    }

    //TODO - Sobrescrever o método para cálculo de preço

    @Override
    public String exibirInformacoes() {
        return super.exibirInformacoes() + " - Garantia: " + garantia;
    }
}
