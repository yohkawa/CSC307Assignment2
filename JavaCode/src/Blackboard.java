import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Central repository for {@link Project}s. Phase 1: notifies observers when the <em>project list</em>
 * changes (create/delete project). Nested story/task edits do not notify yet (Engineer B).
 */
public class Blackboard {

    private final List<Project> projects = new ArrayList<>();
    private final List<BlackboardObserver> observers = new ArrayList<>();
    private int nextProjectId = 1;

    public Project createProject(String name) {
        Project project = new Project(nextProjectId++, name);
        projects.add(project);
        notifyObservers();
        return project;
    }

    public List<Project> getProjects() {
        return Collections.unmodifiableList(projects);
    }

    public Project getProjectById(int id) {
        return projects.stream()
                .filter(project -> project.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public boolean deleteProjectById(int id) {
        boolean removed = projects.removeIf(project -> project.getId() == id);
        if (removed) {
            notifyObservers();
        }
        return removed;
    }

    public void addObserver(BlackboardObserver observer) {
        observers.add(Objects.requireNonNull(observer, "observer"));
    }

    public void removeObserver(BlackboardObserver observer) {
        observers.remove(Objects.requireNonNull(observer, "observer"));
    }

    public void notifyObservers() {
        for (BlackboardObserver observer : List.copyOf(observers)) {
            observer.blackboardChanged();
        }
    }
}
