package strategy.calculadora;

public class Calculadora {
    private Operacao estrategia;

    public void setEstrategia(Operacao estrategia) {
        this.estrategia = estrategia;
    }

    public double calcular(double a, double b) {
        return estrategia.executar(a, b);
    }
}
