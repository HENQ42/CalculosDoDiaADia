public class CalculoSalario extends Calculo {
    private double salarioBruto;
    private double descontos;
    private double beneficios;
    private double salarioLiquido;

    @Override
    public void lerDados() {
        System.out.print("Salário bruto: ");
        salarioBruto = input.nextDouble();
        System.out.print("Descontos: ");
        descontos = input.nextDouble();
        System.out.print("Benefícios: ");
        beneficios = input.nextDouble();
    }

    @Override
    public void calcular() {
        salarioLiquido = salarioBruto - descontos + beneficios;
    }

    @Override
    public void exibirResultado() {
        System.out.printf("Salário líquido: R$%.2f%n", salarioLiquido);
    }
}
