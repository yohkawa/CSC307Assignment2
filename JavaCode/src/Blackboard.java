import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Blackboard {
    private final List<Project> projects;
    private int nextProjectId;

    public Blackboard() {
        this.projects = new ArrayList<>();
        this.nextProjectId = 1;
    }

    public Project createProject(String name) {
        Project project = new Project(nextProjectId++, name);
        projects.add(project);
        return project;
    }

    public List<Project> getProjects() {
        return Collections.unmodifiableList(projects);
    }

    public Project getProjectById(int id) {
        for (Project project : projects) {
            if (project.getId() == id) {
                return project;
            }
        }
        return null;
    }

    public boolean deleteProjectById(int id) {
        for (int i = 0; i < projects.size(); i++) {
            if (projects.get(i).getId() == id) {
                projects.remove(i);
                return true;
            }
        }
        return false;
    }
}

//blackboard.java