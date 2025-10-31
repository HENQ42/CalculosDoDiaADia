import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Calculo> calculos = List.of(
            new CalculoSalario(),
            new CalculoIMC(),
            new ConversaoMoeda(),
            new CalculoJuros(),
            new CalculoEnergia()
        );

        System.out.println("=== SISTEMA DE CÁLCULOS DO DIA A DIA ===");
        System.out.println("1 - Cálculo de Salário Líquido");
        System.out.println("2 - Cálculo de IMC");
        System.out.println("3 - Conversão de Moeda");
        System.out.println("4 - Juros Simples e Compostos");
        System.out.println("5 - Consumo de Energia Elétrica");
        System.out.print("Escolha uma opção: ");
        int opcao = sc.nextInt();

        if (opcao < 1 || opcao > calculos.size()) {
            System.out.println("Opção inválida.");
            return;
        }

        Calculo c = calculos.get(opcao - 1);

        System.out.println();
        c.lerDados();
        c.calcular();
        System.out.println();
        c.exibirResultado();
    }
}
