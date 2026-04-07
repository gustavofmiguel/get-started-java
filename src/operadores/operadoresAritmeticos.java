package operadores;

import java.text.DecimalFormat;
import java.util.Scanner;


public class operadoresAritmeticos {
    public static void main(String[] args){
        var scanner = new Scanner(System.in);
        var df = new DecimalFormat("0.##");

        System.out.println("Informe o primeiro número: ");
        var value1 = scanner.nextFloat();
        System.out.println("Informe o segundo número: ");
        var value2 = scanner.nextFloat();
        var soma = value1 + value2;
        var sub = value1 - value2;
        var divisao = value1 / value2;
        var mult = value1 * value2;

        System.out.printf("%.2f + %.2f = %.2f \n", value1, value2, soma);
        System.out.printf("%.2f - %.2f = %.2f \n", value1, value2, sub);
        System.out.printf("%.2f / %.2f = %.2f \n", value1, value2, divisao);
        System.out.printf("%.2f * %.2f = %.2f \n", value1, value2, mult);

        System.out.printf("A raiz quadrada de %.2f é %.2f e de %.2f é %.2f", value1, Math.sqrt(value1), value2, Math.sqrt(value2));
        System.out.printf("A potência ao quadrado de %.2f é %.2f e de %.2f é %.2f", value1, Math.pow(value1, 2), value2, Math.pow(value2, 2));
        System.out.printf("A potência ao cubo de %.2f é %.2f e de %.2f é %.2f", value1, Math.pow(value1, 3), value2, Math.pow(value2, 3));
    }
}
