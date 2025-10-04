package tp9.ex1;

import java.util.*;

public class ShoppingListManager {
    private final Scanner scanner;
    private final List<String> items = new ArrayList<>();

    public ShoppingListManager(Scanner scanner) {
        this.scanner = scanner;
    }

    public void run() {
        boolean back = false;
        while (!back) {
            System.out.println("\n—— Liste de Courses ——");
            System.out.println("1) Ajouter");
            System.out.println("2) Supprimer");
            System.out.println("3) Afficher");
            System.out.println("4) Rechercher");
            System.out.println("5) Trier A→Z");
            System.out.println("0) Quitter");
            System.out.print("Choix : ");
            String c = scanner.nextLine().trim();

            switch (c) {
                case "1":
                    System.out.print("Article : ");
                    items.add(scanner.nextLine().trim());
                    break;
                case "2":
                    System.out.print("Nom à supprimer : ");
                    items.remove(scanner.nextLine().trim());
                    break;
                case "3":
                    System.out.println("Liste : " + items);
                    break;
                case "4":
                    System.out.print("Mot-clé : ");
                    String q = scanner.nextLine().trim();
                    items.stream()
                         .filter(x -> x.contains(q))
                         .forEach(System.out::println);
                    break;
                case "5":
                    Collections.sort(items);
                    System.out.println("Liste triée !");
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Choix invalide !");
            }
        }
    }
}
