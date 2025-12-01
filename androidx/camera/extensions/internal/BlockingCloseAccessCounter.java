package androidx.camera.extensions.internal;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes.dex */
final class BlockingCloseAccessCounter {
    private static final int COUNTER_DESTROYED_FLAG = -1;
    private AtomicInteger mAccessCount = new AtomicInteger(0);
    private final Condition mDoneCondition;
    private final Lock mLock;

    BlockingCloseAccessCounter() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mLock = reentrantLock;
        this.mDoneCondition = reentrantLock.newCondition();
    }

    boolean tryIncrement() {
        this.mLock.lock();
        try {
            if (this.mAccessCount.get() != -1) {
                this.mAccessCount.getAndIncrement();
                this.mLock.unlock();
                return true;
            }
            this.mLock.unlock();
            return false;
        } catch (Throwable th) {
            this.mLock.unlock();
            throw th;
        }
    }

    void decrement() {
        this.mLock.lock();
        try {
            int andDecrement = this.mAccessCount.getAndDecrement();
            if (andDecrement == -1) {
                throw new IllegalStateException("Unable to decrement. Counter already destroyed");
            }
            if (andDecrement == 0) {
                throw new IllegalStateException("Unable to decrement. No corresponding counter increment");
            }
            this.mDoneCondition.signal();
        } finally {
            this.mLock.unlock();
        }
    }

    void destroyAndWaitForZeroAccess() {
        this.mLock.lock();
        while (!this.mAccessCount.compareAndSet(0, -1)) {
            try {
                try {
                    this.mDoneCondition.await();
                } catch (InterruptedException unused) {
                }
            } finally {
                this.mLock.unlock();
            }
        }
    }
}
