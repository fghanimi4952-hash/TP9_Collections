package tp9.ex1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShoppingListManager manager = new ShoppingListManager(sc);
        manager.run();
        sc.close();
    }
}
