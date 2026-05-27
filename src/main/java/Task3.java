import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class Task3 {

    public class BankStatementBatchProcessor {

        // FIX: AtomicInteger ensures thread-safe increment operation
        // and prevents race conditions caused by processedCount++
        private AtomicInteger processedCount = new AtomicInteger(0);

        public <StatementRecord> void process(List<StatementRecord> records)
                throws InterruptedException {

            ExecutorService executor = Executors.newFixedThreadPool(10);

            for (StatementRecord record : records) {

                executor.submit(() -> {
                    processRecord(record);

                    // FIX: incrementAndGet() performs atomic increment safely
                    processedCount.incrementAndGet();
                });
            }

            executor.shutdown();
            executor.awaitTermination(5, TimeUnit.MINUTES);
        }

        private <StatementRecord> void processRecord(StatementRecord record) {
        }

        public int getProcessedCount() {
            return processedCount.get();
        }
    }
}