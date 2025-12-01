package com.unarin.cordova.beacon;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
class PausableThreadPoolExecutor extends ThreadPoolExecutor {
    private static int KEEP_ALIVE_SECONDS = 30;
    private static int NUMBER_OF_CORES = 1;
    private ReentrantLock pauseLock;
    private boolean paused;
    private Condition unpaused;

    /* JADX WARN: Illegal instructions before constructor call */
    public PausableThreadPoolExecutor(BlockingQueue<Runnable> blockingQueue) {
        int i = NUMBER_OF_CORES;
        super(i, i, KEEP_ALIVE_SECONDS, TimeUnit.SECONDS, blockingQueue);
        ReentrantLock reentrantLock = new ReentrantLock();
        this.pauseLock = reentrantLock;
        this.unpaused = reentrantLock.newCondition();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        this.pauseLock.lock();
        while (this.paused) {
            try {
                try {
                    this.unpaused.await();
                } catch (InterruptedException unused) {
                    thread.interrupt();
                }
            } finally {
                this.pauseLock.unlock();
            }
        }
    }

    public boolean isPaused() {
        return this.paused;
    }

    public void pause() {
        this.pauseLock.lock();
        try {
            this.paused = true;
        } finally {
            this.pauseLock.unlock();
        }
    }

    public void resume() {
        this.pauseLock.lock();
        try {
            this.paused = false;
            this.unpaused.signalAll();
        } finally {
            this.pauseLock.unlock();
        }
    }
}
