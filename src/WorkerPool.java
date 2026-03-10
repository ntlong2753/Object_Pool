import java.util.ArrayList;

public class WorkerPool {
    ArrayList<Worker> pool = new ArrayList<>();

    WorkerPool() {
        for(int i = 0; i < 3; i++) {
            pool.add(new Worker());
        }
    }
    Worker getWorker() {
        if (pool.size() > 0) { // ktra neu danh sach van con
            return pool.remove(0); // thi lay phan tu dau tien
        }
        return null;
    }
    /* ...
    Ví dụ
    pool = [W1, W2, W3]
    sau khi gọi:
    Worker w = getWorker();
    thì
    w = W1
    pool = [W2, W3]
    luc nay phan tu dau tien se la W2
    ... */

    void returnWorker (Worker w) {
        pool.add(w);
    }
}
