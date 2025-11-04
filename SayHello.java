import java.util.Scanner;

public class SayHello {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name please: ");
        String name = scanner.nextLine();
        System.out.println("Bonjour, "+name+" !");
        scanner.close();
    }
}
