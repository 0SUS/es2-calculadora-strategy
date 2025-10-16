package strategy.calculadora;

public class Divisao implements Operacao {
    public double executar(double a, double b) {
        if (b == 0) {
            System.out.println("Erro: divisÃ£o por zero!");
            return 0;
        }
        return a / b;
    }
}
