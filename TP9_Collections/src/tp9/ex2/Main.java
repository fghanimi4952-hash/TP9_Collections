package tp9.ex2;

public class Main {
    public static void main(String[] args) {
        TaskManager m = new TaskManager();
        m.addTask("Écrire la doc", 2);
        m.addTask("Corriger les bugs", 1);
        m.addTask("Préparer démo", 3);

        System.out.println("=== Toutes les tâches ===");
        m.display();

        m.sortByPriority();
        System.out.println("\n=== Tâches triées ===");
        m.display();

        m.updateStatus(2, Status.IN_PROGRESS);
        System.out.println("\n=== Tâches en cours ===");
        m.filterByStatus(Status.IN_PROGRESS).forEach(System.out::println);
    }
}
