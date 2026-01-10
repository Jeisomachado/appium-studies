public class StringExample {

    public static void main(String[] args) {

        // String literal (String Pool)
        String s1 = "Machado";
        String s5 = "Parobé";

        // Criação com new (fora do String Pool)
        String s2 = new String("Welcome");
        String s3 = new String("Welcome");

        // Split por espaço (palavras)
        String s = "Jeison Rodrigo Machado";
        String[] splittedString = s.split(" ");

        System.out.println(splittedString[1]); // Rodrigo
        System.out.println(splittedString[0]);
        System.out.println(splittedString[2]);
    }
}
