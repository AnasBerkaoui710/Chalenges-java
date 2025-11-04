import java.util.Scanner;
public class ShoppingCart {
    public static void main(String[] args){

        int totalPrice=0;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Entrer le nom du produit acheté: ");
        String item = scanner.nextLine();

        System.out.print("Combien vous avez avez acheté de ce produit ?: ");
        int many = scanner.nextInt();

        System.out.print("Quel est le prix de l'unité ?: ");
        int price = scanner.nextInt();

        totalPrice = many * price;

        System.out.println("Votre total prix à payer est: "+totalPrice+ "DHs");

    }
}
