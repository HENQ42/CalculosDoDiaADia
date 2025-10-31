public class CalculoEnergia extends Calculo {
    private double consumo;
    private double custoPorKwh;
    private double valorFinal;

    @Override
    public void lerDados() {
        System.out.print("Consumo (kWh): ");
        consumo = input.nextDouble();
        System.out.print("Custo por kWh (R$): ");
        custoPorKwh = input.nextDouble();
    }

    @Override
    public void calcular() {
        valorFinal = consumo * custoPorKwh;
    }

    @Override
    public void exibirResultado() {
        System.out.printf("Valor total da energia: R$%.2f%n", valorFinal);
    }
}
