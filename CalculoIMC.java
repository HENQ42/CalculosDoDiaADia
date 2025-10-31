public class CalculoIMC extends Calculo {
    private double peso;
    private double altura;
    private double imc;

    @Override
    public void lerDados() {
        System.out.print("Informe o peso (kg): ");
        peso = input.nextDouble();
        System.out.print("Informe a altura (m): ");
        altura = input.nextDouble();
    }

    @Override
    public void calcular() {
        imc = peso / (altura * altura);
    }

    @Override
    public void exibirResultado() {
        System.out.printf("IMC = %.2f ", imc);
        if (imc < 18.5) System.out.println("(Abaixo do peso)");
        else if (imc < 25) System.out.println("(Peso normal)");
        else if (imc < 30) System.out.println("(Sobrepeso)");
        else System.out.println("(Obesidade)");
    }
}
