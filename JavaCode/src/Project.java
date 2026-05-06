import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * A planning container holding {@link Story} items.
 */
public class Project {

    private final int id;
    private final String name;
    private final List<Story> stories = new ArrayList<>();
    private int nextStoryId = 1;

    public Project(int id, String name) {
        if (id < 0) {
            throw new IllegalArgumentException("id must not be negative");
        }
        this.id = id;
        this.name = validateName(name);
    }

    private static String validateName(String name) {
        Objects.requireNonNull(name, "name");
        String trimmed = name.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        return trimmed;
    }

    public Story createStory(String title) {
        Story story = new Story(nextStoryId++, title);
        stories.add(story);
        return story;
    }

    public Story getStoryById(int storyId) {
        return stories.stream()
                .filter(story -> story.getId() == storyId)
                .findFirst()
                .orElse(null);
    }

    public boolean deleteStoryById(int storyId) {
        return stories.removeIf(story -> story.getId() == storyId);
    }

    public List<Story> getStories() {
        return Collections.unmodifiableList(stories);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "#" + id + " " + name;
    }
}
