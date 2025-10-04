package tp9.ex5;

import java.util.*;

public class Library {
    private final List<Book> books = new ArrayList<>();
    private final Map<Book, Integer> stock = new HashMap<>();
    private final Map<User, List<Book>> loans = new HashMap<>();

    public void addBook(Book b, int qty) {
        if (!books.contains(b))
            books.add(b);
        stock.put(b, stock.getOrDefault(b, 0) + qty);
    }

    public boolean lendBook(User u, Book b) {
        int qty = stock.getOrDefault(b, 0);
        if (qty <= 0) return false;
        stock.put(b, qty - 1);
        loans.computeIfAbsent(u, k -> new ArrayList<>()).add(b);
        return true;
    }

    public boolean returnBook(User u, Book b) {
        List<Book> list = loans.get(u);
        if (list != null && list.remove(b)) {
            stock.put(b, stock.getOrDefault(b, 0) + 1);
            return true;
        }
        return false;
    }

    public List<Book> listAvailable() {
        List<Book> available = new ArrayList<>();
        for (Book b : books)
            if (stock.getOrDefault(b, 0) > 0)
                available.add(b);
        return available;
    }

    public List<Book> listLoans(User u) {
        return loans.getOrDefault(u, Collections.emptyList());
    }
}
