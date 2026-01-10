public class MethodsDemo {

    public static void main(String[] args) {

        // Criando um objeto da classe para chamar o método
        MethodsDemo demo = new MethodsDemo();
        demo.getData();
    }

    // Método fora do main
    public String getData() {
        System.out.println("Hello from getData method");
        return"Jeison Machado";
    }
}
