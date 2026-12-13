package shop.concurrency;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Потокобезпечна статистика: лічильники — AtomicInteger, сума виручки (BigDecimal не атомарний) — під ReentrantLock.
 */
public final class ProcessingStats {

    private final AtomicInteger succeeded = new AtomicInteger();
    private final AtomicInteger failed = new AtomicInteger();
    private final ReentrantLock lock = new ReentrantLock();
    private BigDecimal revenue = BigDecimal.ZERO;

    ProcessingStats() {}

    void recordSuccess(BigDecimal amount) {
        succeeded.incrementAndGet();
        lock.lock();
        try {
            revenue = revenue.add(amount);
        } finally {
            lock.unlock();
        }
    }

    void recordFailure() {
        failed.incrementAndGet();
    }

    public int succeeded() { return succeeded.get(); }

    public int failed() { return failed.get(); }

    public BigDecimal revenue() {
        lock.lock();
        try {
            return revenue;
        } finally {
            lock.unlock();
        }
    }

    @Override
    public String toString() {
        return "успішно=" + succeeded() + ", з помилкою=" + failed() + ", виручка=" + revenue();
    }
}
