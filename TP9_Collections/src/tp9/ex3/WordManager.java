package tp9.ex3;

import java.util.*;
import java.util.Locale;

public class WordManager {
    private final String rawText;
    private final Set<String> hashSet = new HashSet<>();
    private final Set<String> linkedSet = new LinkedHashSet<>();
    private final Set<String> treeSet = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

    public WordManager(String text) {
        this.rawText = text;
    }

    public void parse() {
        String[] tokens = rawText.toLowerCase(Locale.ROOT).split("[^a-zA-Z]+");
        for (String t : tokens)
            if (!t.isEmpty()) {
                hashSet.add(t);
                linkedSet.add(t);
                treeSet.add(t);
            }
    }

    public void display() {
        System.out.println("HashSet : " + hashSet);
        System.out.println("LinkedHashSet : " + linkedSet);
        System.out.println("TreeSet : " + treeSet);
    }
}
