import java.util.Scanner;

public class Hola {
    public static void main(String args[]) {
        System.out.println("hola");
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escribe tu nombre:");
        String n = scanner.nextLine();
        System.out.println("Hola "+n);
        scanner.close();
    }
}