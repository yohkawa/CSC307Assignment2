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
                case 3 -> listAllProjects();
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
        System.out.println("3) List projects");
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
            System.out.println("1) Add story");
            System.out.println("2) Open story");
            System.out.println("3) List stories");
            System.out.println("0) Back");

            int choice = readInt("Choose: ");
            switch (choice) {
                case 1 -> addStory(project);
                case 2 -> openStory(project);
                case 3 -> listStories(project);
                case 0 -> inProject = false;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void addStory(Project project) {
        String title = readNonEmpty("Story title: ");
        Story story = project.createStory(title);
        System.out.println("Created story #" + story.getId() + ": " + story.getTitle());
    }

    private void openStory(Project project) {
        listStories(project);
        if (project.getStories().isEmpty()) {
            return;
        }

        int storyId = readInt("Story id: ");
        Story story = project.getStoryById(storyId);
        if (story == null) {
            System.out.println("Story not found.");
            return;
        }

        storyMenu(story);
    }

    private void storyMenu(Story story) {
        boolean inStory = true;
        while (inStory) {
            System.out.println("\n--- Story: " + story.getTitle() + " ---");
            System.out.println("1) Add task");
            System.out.println("2) List tasks");
            System.out.println("3) Delete task");
            System.out.println("0) Back");

            int choice = readInt("Choose: ");
            switch (choice) {
                case 1 -> addTask(story);
                case 2 -> listTasks(story);
                case 3 -> deleteTask(story);
                case 0 -> inStory = false;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void addTask(Story story) {
        String title = readNonEmpty("Task title: ");
        Task task = story.createTask(title);
        System.out.println("Created task #" + task.getId() + ": " + task.getTitle());
    }

    private void deleteTask(Story story) {
        listTasks(story);
        if (story.getTasks().isEmpty()) {
            return;
        }

        int taskId = readInt("Task id to delete: ");
        boolean deleted = story.deleteTaskById(taskId);

        if (deleted) {
            System.out.println("Task deleted.");
        } else {
            System.out.println("Task not found.");
        }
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

    private void listStories(Project project) {
        List<Story> stories = project.getStories();
        if (stories.isEmpty()) {
            System.out.println("No stories yet.");
            return;
        }

        System.out.println("\nStories:");
        for (Story story : stories) {
            System.out.println("  #" + story.getId() + " " + story.getTitle());
        }
    }

    private void listTasks(Story story) {
        List<Task> tasks = story.getTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }

        System.out.println("\nTasks:");
        for (Task task : tasks) {
            System.out.println("  #" + task.getId() + " " + task.getTitle());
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

//main.java