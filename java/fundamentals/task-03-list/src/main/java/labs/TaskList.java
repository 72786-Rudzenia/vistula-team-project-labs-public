package labs;
import java.util.*;
public class TaskList {
    private final List<String> tasks = new ArrayList<>();
    public void add(String title) {
        tasks.add(title);
    }
    public boolean remove(String title) {
        return tasks.remove(title);
    }
    public List<String> all() {
        return new ArrayList<>(tasks);
    }
    public List<String> containing(String text) {
        return tasks.stream().filter(task -> task.contains(text)).collect(Collectors.toList());
    }
}
