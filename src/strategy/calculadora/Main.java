package strategy.calculadora;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculadora calc = new Calculadora();
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n=== Calculadora Strategy ===");
            System.out.println("Escolha a operaÃ§Ã£o:");
            System.out.println("1 - Soma");
            System.out.println("2 - SubtraÃ§Ã£o");
            System.out.println("3 - MultiplicaÃ§Ã£o");
            System.out.println("4 - DivisÃ£o");
            System.out.println("0 - Sair");
            System.out.print("OpÃ§Ã£o: ");
            int opcao = sc.nextInt();

            if (opcao == 0) break;

            System.out.print("Digite o primeiro nÃºmero: ");
            double a = sc.nextDouble();
            System.out.print("Digite o segundo nÃºmero: ");
            double b = sc.nextDouble();

            switch (opcao) {
                case 1:
                    calc.setEstrategia(new Soma());
                    break;
                case 2:
                    calc.setEstrategia(new Subtracao());
                    break;
                case 3:
                    calc.setEstrategia(new Multiplicacao());
                    break;
                case 4:
                    calc.setEstrategia(new Divisao());
                    break;
                default:
                    System.out.println("OpÃ§Ã£o invÃ¡lida!");
                    continue;
            }

            double resultado = calc.calcular(a, b);
            System.out.println("Resultado: " + resultado);
        }

        sc.close();
        System.out.println("Encerrando a calculadora...");
    }
}
