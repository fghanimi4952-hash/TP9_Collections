package tp9.ex2;

import java.util.*;
import java.util.stream.Collectors;

public class TaskManager {
    private final List<Task> tasks = new ArrayList<>();

    public void addTask(String desc, int priority) {
        tasks.add(new Task(desc, priority));
    }

    public void removeTask(int id) {
        tasks.removeIf(t -> t.getId() == id);
    }

    public void updateStatus(int id, Status s) {
        for (Task t : tasks)
            if (t.getId() == id)
                t.setStatus(s);
    }

    public List<Task> filterByStatus(Status s) {
        return tasks.stream().filter(t -> t.getStatus() == s).collect(Collectors.toList());
    }

    public void sortByPriority() {
        tasks.sort(Comparator.comparing(Task::getPriority));
    }

    public void display() {
        tasks.forEach(System.out::println);
    }
}
