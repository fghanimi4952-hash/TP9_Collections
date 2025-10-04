package tp9.ex4;

import java.util.*;
import java.util.stream.Collectors;

public class DictionaryManager {
    private final Map<String, String> hashMap = new HashMap<>();
    private final Map<String, String> linkedMap = new LinkedHashMap<>();
    private final NavigableMap<String, String> treeMap = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    public void add(String eng, String fr) {
        hashMap.put(eng, fr);
        linkedMap.put(eng, fr);
        treeMap.put(eng, fr);
    }

    public String translate(String eng) {
        return hashMap.get(eng);
    }

    public void display() {
        System.out.println("HashMap : " + hashMap);
        System.out.println("LinkedHashMap : " + linkedMap);
        System.out.println("TreeMap : " + treeMap);
    }

    public Map<String, String> searchByPrefix(String prefix) {
        return treeMap.entrySet().stream()
                .filter(e -> e.getKey().startsWith(prefix))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
