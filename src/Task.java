public class Task {
    String title;
    boolean done;

    public Task(String title, boolean done) {
        this.title = title;
        this.done = done;
    }

    public Task(String title) {
        this.title = title;
        this.done = false;
    }
}