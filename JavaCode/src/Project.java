import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Project {
    private final int id;
    private final String name;
    private final List<Story> stories;
    private int nextStoryId;

    public Project(int id, String name) {
        this.id = id;
        this.name = name;
        this.stories = new ArrayList<>();
        this.nextStoryId = 1;
    }

    public Story createStory(String title) {
        Story story = new Story(nextStoryId++, title);
        stories.add(story);
        return story;
    }

    public Story getStoryById(int storyId) {
        for (Story story : stories) {
            if (story.getId() == storyId) {
                return story;
            }
        }
        return null;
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
}

//project.java