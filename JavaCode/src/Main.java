import java.util.List;
import java.util.Scanner;

public class Main {
    private final Scanner scanner;
    private final Blackboard blackboard;

    public Main() {
        this.scanner = new Scanner(System.in);
        this.blackboard = new Blackboard();
    }

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Choose: ");
            switch (choice) {
                case 1 -> createProject();
                case 2 -> openProject();
                case 3 -> deleteProject();
                case 4 -> listAllProjects();
                case 0 -> running = false;
                default -> System.out.println("Invalid choice.");
            }
        }
        System.out.println("Bye.");
    }

    private void printMainMenu() {
        System.out.println("\n=== Blackboard CLI ===");
        System.out.println("1) Create project");
        System.out.println("2) Open project");
        System.out.println("3) Delete project");
        System.out.println("4) List projects");
        System.out.println("0) Exit");
    }

    private void createProject() {
        String name = readNonEmpty("Project name: ");
        Project project = blackboard.createProject(name);
        System.out.println("Created project #" + project.getId() + ": " + project.getName());
    }

    private void openProject() {
        listAllProjects();
        if (blackboard.getProjects().isEmpty()) {
            return;
        }
        int projectId = readInt("Project id: ");
        Project project = blackboard.getProjectById(projectId);
        if (project == null) {
            System.out.println("Project not found.");
            return;
        }
        projectMenu(project);
    }

    private void projectMenu(Project project) {
        boolean inProject = true;
        while (inProject) {
            System.out.println("\n--- Project: " + project.getName() + " ---");
            System.out.println("1) Manage stories ");
            System.out.println("0) Back");

            int choice = readInt("Choose: ");
            switch (choice) {
                case 1 -> launchStoryModule(project);
                case 0 -> inProject = false;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void launchStoryModule(Project project) {
        System.out.println(
                "Story/task flow is intentionally left for teammates. " +
                "Integration point: launchStoryModule(Project project).");
        System.out.println("Current project context: #" + project.getId() + " " + project.getName());
    }

    private void deleteProject() {
        listAllProjects();
        if (blackboard.getProjects().isEmpty()) {
            return;
        }
        int projectId = readInt("Project id to delete: ");
        boolean deleted = blackboard.deleteProjectById(projectId);
        System.out.println(deleted ? "Project deleted." : "Project not found.");
    }

    private void listAllProjects() {
        List<Project> projects = blackboard.getProjects();
        if (projects.isEmpty()) {
            System.out.println("No projects yet.");
            return;
        }
        System.out.println("\nProjects:");
        for (Project project : projects) {
            System.out.println("  #" + project.getId() + " " + project.getName());
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            try {
                return Integer.parseInt(raw);
            } catch (NumberFormatException ignored) {
                System.out.println("Enter a number.");
            }
        }
    }

    private String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Value cannot be empty.");
        }
    }
}
