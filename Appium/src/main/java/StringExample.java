public class StringExample {

    public static void main(String[] args) {

        // String é um objeto em Java
        // String literal (fica no String Pool)
        String s  = "Jeison";
        String s1 = "Machado";
        String s5 = "Parobé";

        // Criação usando o operador new
        // Esses objetos NÃO ficam no String Pool
        String s2 = new String("Welcome");
        String s3 = new String("Welcome");
    }
}
