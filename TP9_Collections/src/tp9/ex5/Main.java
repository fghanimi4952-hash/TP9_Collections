package tp9.ex5;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();

        Book b1 = new Book("978-0134685991", "Effective Java", "Joshua Bloch");
        Book b2 = new Book("978-0596009205", "Head First Java", "Kathy Sierra");
        lib.addBook(b1, 2);
        lib.addBook(b2, 1);

        User alice = new User(1, "Alice");
        User bob = new User(2, "Bob");

        System.out.println("Disponibles : " + lib.listAvailable());
        lib.lendBook(alice, b1);
        System.out.println("Après emprunt : " + lib.listAvailable());
        lib.returnBook(alice, b1);
        System.out.println("Après retour : " + lib.listAvailable());
    }
}
