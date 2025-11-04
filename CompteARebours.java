import java.util.Scanner;

public class CompteARebours {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter un temps: ");
        int time = scanner.nextInt();
        for (time=time;time>=0; time--){
            System.out.print("  "+time);
        }
        scanner.close();
    }
}
