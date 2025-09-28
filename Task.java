import java.time.LocalTime;

public class Task {
    String description;
    LocalTime start;
    LocalTime end;

    public Task(String description, LocalTime start, LocalTime end) {
        this.description = description;
        this.start = start;
        this.end = end;
    }

    @Override
    public String toString() {
        return start + " - " + end + " : " + description;
    }
}
