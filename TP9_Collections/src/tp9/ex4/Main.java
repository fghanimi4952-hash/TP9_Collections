package tp9.ex4;

import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DictionaryManager dict = new DictionaryManager();
        dict.add("apple", "pomme");
        dict.add("banana", "banane");
        dict.add("cherry", "cerise");
        dict.display();

        Scanner sc = new Scanner(System.in);
        System.out.print("Mot à chercher : ");
        String prefix = sc.nextLine();
        Map<String, String> res = dict.searchByPrefix(prefix);
        System.out.println("Résultat : " + res);
        sc.close();
    }
}
