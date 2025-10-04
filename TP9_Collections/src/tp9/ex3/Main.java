package tp9.ex3;

public class Main {
    public static void main(String[] args) {
        String text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit.";
        WordManager wm = new WordManager(text);
        wm.parse();
        wm.display();
    }
}
