public class Main {
    public static void main(String[] args) {
        WorkerPool pool = new WorkerPool();
        Worker w = pool.getWorker();
        w.work();
        pool.returnWorker(w);
    }
}