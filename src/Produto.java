public class Produto {
    private String nome;
    private double preco;

    public String exibirInformacoes(){
        return nome + " - Preço normal: R$" + preco;
    }

    //TODO - Criar um método para calcular o preço.

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}
