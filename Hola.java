import java.util.Scanner;

public class Hola {
    public static void main(String args[]) {
        System.out.println("hola");
        Scanner scanner = new Scanner(System.in);
        String n = "";
        int c = 0;
        while (n == "" || n== "\n") {
            if (c > 0) System.out.println("El nombre no puede estar vacio");
            System.out.println("Escribe tu nombre:");
            n = scanner.nextLine();
            c++;
        }
        System.out.println("Hola "+n);
        scanner.close();
    }
}