public class StringExample {

    public static void main(String[] args) {

        // String literal (String Pool)
        String s1 = "Machado";

        // Criação com new (fora do String Pool)
        String s2 = new String("Welcome");
        String s3 = new String("Welcome");

        String s = "Jeison Rodrigo Machado";

        // Remove o sobrenome "Machado"
        String[] result = s.split("Machado");
        System.out.println(result[0].trim()); // Jeison Rodrigo

        // Percorrendo a String caractere por caractere
        for (int i = 0; i < s.length(); i++) {
            System.out.println(s.charAt(i));
        }
    }
}
