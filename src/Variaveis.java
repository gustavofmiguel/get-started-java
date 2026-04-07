import java.util.ArrayList;

public class Variaveis {
    public static void main(String[] args) {
        int minhaIdadade = 25;
        String meuNome = "Gustavo";

        var nomeVariavel = "teste";
        var valorVariavel = 10;
        /*

        byte = 8 bits Vai do -128 a 127
        short = 16 bits vai de -32.768 a 32.767
        int = 32 bits -2.147.483.648 a 2.147 483.647
        long = 64 bits

        Numero decimais
        Float = 32 bits = precisão simples
        double = 64 bits = precisão dupla

        */

        byte b = 100;
        short s = 10000;
        int a = 100;
        long l = 100000L;
        float f = 100.0F;
        double d = 10.5;
        char ch = 'c';
        String str = "Gustavo";
        boolean bool = true;
        int[] colecaoDeInteiro = {1, 2, 3, 4, 5};
        int[] meusNumeros = new int[5];


        if (b > 101) {
            System.out.println("Verdadeiro");
        } else {
            System.out.println("Falso");
        }

        System.out.println(colecaoDeInteiro.length);
        System.out.println(colecaoDeInteiro[0]);

        ArrayList<String> nomes = new ArrayList<>();
        nomes.add("Gustavo");
        nomes.add("Maria");
        nomes.add("João");
        nomes.add("Fernanda");

        /*
        System.out.println(nomes.get(2));
        nomes.remove(1);
        nomes.remove("João");
        System.out.println(nomes.get(1));
        */

        /*
        for (int i = 0; i < nomes.size(); i++) {
            System.out.println(nomes.get(i));
        }

        */

        int contador = 0;
        while (contador < 10) {
            System.out.println("Estou no While");
            contador++;
        }

        double resultado = 0.0;
        int resultadoInt = (int) resultado;

        int meuInt = 10;
        double meuDouble = meuInt;
    }
}
