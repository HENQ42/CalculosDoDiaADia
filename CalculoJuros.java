public class CalculoJuros extends Calculo implements Temporal {
    private double capital;
    private double taxa;
    private double tempo;
    private double jurosSimples;
    private double montanteComposto;

    @Override
    public void lerDados() {
        System.out.print("Capital inicial: ");
        capital = input.nextDouble();
        System.out.print("Taxa de juros (%): ");
        taxa = input.nextDouble() / 100;
        System.out.print("Tempo (meses): ");
        tempo = input.nextDouble();
    }

    @Override
    public void definirTempo(double tempo) {
        this.tempo = tempo;
    }

    @Override
    public void calcular() {
        jurosSimples = capital * taxa * tempo;
        montanteComposto = capital * Math.pow(1 + taxa, tempo);
    }

    @Override
    public void exibirResultado() {
        System.out.printf("Juros simples: R$%.2f%n", jurosSimples);
        System.out.printf("Montante com juros compostos: R$%.2f%n", montanteComposto);
    }
}
