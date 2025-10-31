import java.util.Scanner;

public abstract class Calculo implements Calculavel, Exibivel {
    protected Scanner input = new Scanner(System.in);
    public abstract void lerDados();
}
