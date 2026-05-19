import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //CADASTRAMENTO DE PRODUTOS - OU SEJA, CRIANDO MEUS OBJETOS
        ProdutoAlimenticio arroz = new ProdutoAlimenticio();
        arroz.setNome("Arroz Tio João");
        arroz.setPreco(5);
        arroz.setPrazoValidade("3 meses");

        ProdutoEletronico tv = new ProdutoEletronico();
        tv.setNome("TV LG 40''");
        tv.setPreco(2000);
        tv.setGarantia("12 meses");

        //ENTRADA DE DADOS:
        Scanner teclado = new Scanner(System.in);
        System.out.println("Informe o dia da semana: ");
        String diaSemana = teclado.nextLine();

        System.out.println(tv.exibirInformacoes());
    }
}