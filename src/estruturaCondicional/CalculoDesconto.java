package estruturaCondicional;

import java.util.Scanner;

public class CalculoDesconto {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);

        System.out.print("Insira o valor da compra: ");
        var value = scanner.nextDouble();

        if (value < 100){
            System.out.println("Valor não elegivel para desconto");
        }
        else if (value < 300) {
            System.out.printf("Valor de R$ %.2f é elegivel para 10%% desconto, total: R$ %.2f%n", value, value - (value * 0.10));
        }
        else if (value < 500){
            System.out.printf("Valor de R$ %.2f é elegivel para 20%% desconto, total: R$ %.2f%n", value, value - (value * 0.20));
        }
        else {
            System.out.printf("Valor de R$ %.2f é elegivel para 30%% desconto, total: R$ %.2f%n", value, value - (value * 0.30));
        }
    }
}
