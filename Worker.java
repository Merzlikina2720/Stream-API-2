public class Worker {
    private final OnTaskDoneListener callback;

    public Worker(OnTaskDoneListener callback) {
        this.callback = callback;
    }

    public void start() {
        for (int i = 1; i < 101; i++) {
            callback.onDone("Task " + i + " is done");
        }
    }
}