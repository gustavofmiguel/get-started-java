import java.util.Scanner;

public class Main {

    private final static String WELCOME_MESSAGE = "Olá, informe seu nome: ";

    public static void main(String[] args){
        Scanner scanner =  new Scanner(System.in);
        System.out.println(WELCOME_MESSAGE);
        String name = scanner.next();
        System.out.println("informe a sua idade: ");
        int age = scanner.nextInt();

        System.out.println("Olá " + name + " Sua idade é " + age);
        System.out.printf("Olá %s Sua idade é %s \n", name, age);
    }
}