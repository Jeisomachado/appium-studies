public class CoreJavaBrushUp1 {

    public static void main(String[] args) {

        // Variáveis primitivas
        int myNum = 5;
        String website = "Jeison teste";
        char letter = 'r';
        double dec = 9.99;
        boolean myCard = true;

        System.out.println(myNum + " Teste do Jeison");
        System.out.println(website);

        // Arrays
        int[] arr = new int[5];
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 4;
        arr[4] = 6;

        int[] arr2 = {1, 2, 4, 5, 6, 7, 8, 9, 10, 122};

        // For loop - array 1
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        // For loop - array 2
        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i]);
        }

        // Array de Strings
        String[] name = {"Mateu", "Caio", "Telo"};

        for (int i =0; i<name.length; i++) {
            System.out.println(name[i]);
        }
    }
}
