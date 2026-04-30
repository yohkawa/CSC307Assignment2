import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Story {
    private final int id;
    private final String title;
    private final List<Task> tasks;
    private int nextTaskId;

    public Story(int id, String title) {
        this.id = id;
        this.title = title;
        this.tasks = new ArrayList<>();
        this.nextTaskId = 1;
    }

    public Task createTask(String title) {
        Task task = new Task(nextTaskId++, title);
        tasks.add(task);
        return task;
    }

    public Task getTaskById(int taskId) {
        for (Task task : tasks) {
            if (task.getId() == taskId) {
                return task;
            }
        }
        return null;
    }

    public boolean deleteTaskById(int taskId) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == taskId) {
                tasks.remove(i);
                return true;
            }
        }
        return false;
    }

    public List<Task> getTasks() {
        return Collections.unmodifiableList(tasks);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}

//story.java