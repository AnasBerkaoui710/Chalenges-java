import java.util.Scanner;


public class ATM {
    public static void main(String[] args) {
       int solde=0;




        while(true) {
            System.out.println("\n 1. Consulter le solde\n"+
                    "2. Dépôt\n" +
                    "3. Retrait\n"+
                    "4. Quitter");
            Scanner scanner = new Scanner(System.in);
            System.out.print("Entrer un choix (1-4): ");
            int choice = scanner.nextInt();

            if(choice == 4)break;



            switch (choice) {
                case 1:
                    System.out.print("Votre solde est "+solde);
                    break;
                case 2:

                    System.out.print("Entrer un dépot: ");
                    int depot = scanner.nextInt();
                    solde += depot;
                    System.out.print("Votre solde a ete ajouté avec succés:");
                    break;
                case 3:
                    System.out.print("Entrer un retrait: ");
                    int retrait = scanner.nextInt();
                    solde -= retrait;
                    System.out.print("Votre retrait a ete ajouté avec succés:");
                    break;
                default:
                    System.out.print("invalid choice, please enter a value (1-4)");
                    break;

            }
        }

    }
}
