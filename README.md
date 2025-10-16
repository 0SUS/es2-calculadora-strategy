# Calculadora com Padrão Strategy

Este projeto é uma simples aplicação de console em Java que demonstra o uso do padrão de projeto **Strategy**. A aplicação é uma calculadora que pode realizar operações de soma, subtração, multiplicação e divisão. O principal objetivo é ilustrar como o padrão Strategy permite a troca dinâmica de algoritmos em tempo de execução.

## Estrutura do Projeto

O projeto está organizado da seguinte forma:

```
src/
└── strategy/
    └── calculadora/
        ├── Operacao.java
        ├── Soma.java
        ├── Subtracao.java
        ├── Multiplicacao.java
        ├── Divisao.java
        ├── Calculadora.java
        └── Main.java
```

## Como Compilar e Executar

Para compilar e executar o projeto, siga os passos abaixo:

1.  **Compilar:**
    ```
    javac src\strategy\calculadora\*.java
    ```

2.  **Executar:**
    ```
    java -cp src strategy.calculadora.Main
    ```

## O Padrão Strategy

O padrão Strategy é um padrão de projeto comportamental que permite definir uma família de algoritmos, encapsular cada um deles e torná-los intercambiáveis. O Strategy permite que o algoritmo varie independentemente dos clientes que o utilizam.

Neste projeto, o padrão Strategy é implementado da seguinte forma:

### 1. A Interface `Operacao` (Strategy)

A interface `Operacao` define o contrato para todas as operações (estratégias) da calculadora. Ela declara um único método, `executar`, que recebe dois números e retorna o resultado da operação.

```java
public interface Operacao {
    double executar(double a, double b);
}
```

### 2. As Classes de Operação (Concrete Strategies)

As classes `Soma`, `Subtracao`, `Multiplicacao` e `Divisao` são as implementações concretas da interface `Operacao`. Cada uma dessas classes encapsula um algoritmo específico para a operação matemática que representa.

**Exemplo: `Soma.java`**
```java
public class Soma implements Operacao {
    public double executar(double a, double b) {
        return a + b;
    }
}
```

### 3. A Classe `Calculadora` (Context)

A classe `Calculadora` é o contexto que utiliza uma estratégia. Ela possui uma referência a um objeto `Operacao` e um método `setEstrategia` que permite a troca da estratégia em tempo de execução. O método `calcular` delega a execução da operação para a estratégia atual.

```java
public class Calculadora {
    private Operacao estrategia;

    public void setEstrategia(Operacao estrategia) {
        this.estrategia = estrategia;
    }

    public double calcular(double a, double b) {
        return estrategia.executar(a, b);
    }
}
```

### 4. A Classe `Main` (Cliente)

A classe `Main` atua como o cliente que utiliza o contexto e as estratégias. Ela é responsável por:

*   Apresentar o menu de opções ao usuário.
*   Receber a escolha da operação e os números.
*   Instanciar a estratégia apropriada e configurá-la no contexto (`Calculadora`).
*   Chamar o método `calcular` do contexto para obter o resultado.

```java
// ...
switch (opcao) {
    case 1:
        calc.setEstrategia(new Soma());
        break;
    case 2:
        calc.setEstrategia(new Subtracao());
        break;
    // ...
}

double resultado = calc.calcular(a, b);
// ...
```

## Benefícios do Uso do Padrão Strategy

*   **Flexibilidade e Extensibilidade:** Novas operações podem ser adicionadas sem modificar o código da calculadora. Basta criar uma nova classe que implemente a interface `Operacao`.
*   **Princípio Aberto/Fechado:** O projeto está aberto para extensão (novas operações) e fechado para modificação (o código da `Calculadora` não precisa ser alterado).
*   **Código mais Limpo:** Evita o uso de condicionais (if-else ou switch) complexos no contexto para selecionar o algoritmo. A lógica de cada operação fica isolada em sua própria classe.
