package operadores;

import java.time.OffsetDateTime;
import java.util.Scanner;

public class exibaNomeEIdade {
    public static void main(String[] args){
       var scanner = new Scanner(System.in);
       var anoBase = OffsetDateTime.now().getYear();
       System.out.println("Insira seu nome ");
       var nome = scanner.next();
       System.out.println("Insira seu ano de nascimento ");
       var ano = scanner.nextInt();
       var idade = anoBase - ano;
       System.out.printf("Olá, %s, você tem %s anos ", nome, idade);

    }
}
