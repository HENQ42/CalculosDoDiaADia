public class ConversaoMoeda extends Calculo implements Conversivel {
    private double valor;
    private double cotacao;
    private double convertido;

    @Override
    public void lerDados() {
        System.out.print("Valor em Real: ");
        valor = input.nextDouble();
        System.out.print("Cotação do Dólar: ");
        cotacao = input.nextDouble();
    }

    @Override
    public void converter() {
        convertido = valor / cotacao;
    }

    @Override
    public void calcular() {
        converter();
    }

    @Override
    public void exibirResultado() {
        System.out.printf("R$%.2f equivalem a $%.2f%n", valor, convertido);
    }
}
