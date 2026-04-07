/*
Escreva um código que o usuário entre com um primeiro número, um segundo número maior que o primeiro
e escolhe entre a opção par e impar, com isso o código deve informar todos os números pares ou ímpares
(de acordo com a seleção inicial) no intervalo de números informados, incluindo os números informados e
em ordem decrescente;

 */
package estruturaCondicional;
import java.util.Scanner;

public class CalculoNumeros {
    public static void main (String[] args){

        var scanner = new Scanner(System.in);
        System.out.println("Informe um número: ");
        var number = scanner.nextInt();
        var keepVerify = true;

        while (keepVerify){
            System.out.println("Informe o segundo número para verificar \n");
            var toVerify = scanner.nextInt();
            if (toVerify < number){
                System.out.printf("Informe um número maior que %s ", number);
                continue;
            }
            var result = toVerify % number;
            keepVerify = result == 0;
            System.out.printf("%s %% %s = %s \n", toVerify, number, result);
        }
    }
}
