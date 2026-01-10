import java.util.ArrayList;

public class CoreJava {

    public static void main(String[] args) {

        // Declaração e inicialização de um array de inteiros
        int[] arr2 = {1, 2, 4, 5, 6, 7, 8, 9, 10, 122};

        // Loop for tradicional para percorrer o array
        for (int i = 0; i < arr2.length; i++) {

            // Verifica se o número é par (múltiplo de 2)
            if (arr2[i] % 2 == 0) {

                // Se for par, imprime apenas o número
                System.out.println(arr2[i]);

            } else {

                // Se for ímpar, imprime uma mensagem explicativa
                System.out.println(arr2[i] + " is not multiple of 2");
            }
        }

        // Criação de um ArrayList (lista dinâmica)
        ArrayList <String> a = new  ArrayList<String>();
        a.add("Jeison");
        a.add("Evoluiu");
        a.add("DEominado");
        
        System.out.println(a.get(1));
        
        // Obs: esse ArrayList ainda não está sendo utilizado
    }
}
