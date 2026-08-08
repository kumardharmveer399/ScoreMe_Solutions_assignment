import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Task3 {

    // FIX: AtomicInteger makes counter updates atomic and thread-safe.
    // The original int counter allowed multiple worker threads to read,
    // increment, and overwrite the same value, causing lost increments.
    private AtomicInteger processedCount = new AtomicInteger(0);

    public void process(List<StatementRecord> records) {
        ExecutorService executor = Executors.newFixedThreadPool(10);

        for (StatementRecord record : records) {
            executor.submit(() -> {
                processRecord(record);

                // FIX: Use an atomic increment because this code is executed
                // concurrently by multiple threads.
                processedCount.incrementAndGet();
            });
        }

        executor.shutdown();

        try {
            executor.awaitTermination(5, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public int getProcessedCount() {
        // FIX: AtomicInteger values must be read using get().
        return processedCount.get();
    }

   
}