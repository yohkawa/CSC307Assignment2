import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Story {
    private final int id;
    private final String title;


    public Story(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }
}