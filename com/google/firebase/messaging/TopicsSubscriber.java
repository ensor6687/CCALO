package com.google.firebase.messaging;

import android.content.Context;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
class TopicsSubscriber {
    static final String ERROR_INTERNAL_SERVER_ERROR = "INTERNAL_SERVER_ERROR";
    static final String ERROR_SERVICE_NOT_AVAILABLE = "SERVICE_NOT_AVAILABLE";
    private static final long MAX_DELAY_SEC = TimeUnit.HOURS.toSeconds(8);
    private static final long MIN_DELAY_SEC = 30;
    private static final long RPC_TIMEOUT_SEC = 30;
    private final Context context;
    private final FirebaseMessaging firebaseMessaging;
    private final Metadata metadata;
    private final GmsRpc rpc;
    private final TopicsStore store;
    private final ScheduledExecutorService syncExecutor;
    private final Map<String, ArrayDeque<TaskCompletionSource<Void>>> pendingOperations = new ArrayMap();
    private boolean syncScheduledOrRunning = false;

    static Task<TopicsSubscriber> createInstance(final FirebaseMessaging firebaseMessaging, final Metadata metadata, final GmsRpc gmsRpc, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return Tasks.call(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.TopicsSubscriber$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return TopicsSubscriber.lambda$createInstance$0(context, scheduledExecutorService, firebaseMessaging, metadata, gmsRpc);
            }
        });
    }

    static /* synthetic */ TopicsSubscriber lambda$createInstance$0(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, Metadata metadata, GmsRpc gmsRpc) throws Exception {
        return new TopicsSubscriber(firebaseMessaging, metadata, TopicsStore.getInstance(context, scheduledExecutorService), gmsRpc, context, scheduledExecutorService);
    }

    private TopicsSubscriber(FirebaseMessaging firebaseMessaging, Metadata metadata, TopicsStore topicsStore, GmsRpc gmsRpc, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.firebaseMessaging = firebaseMessaging;
        this.metadata = metadata;
        this.store = topicsStore;
        this.rpc = gmsRpc;
        this.context = context;
        this.syncExecutor = scheduledExecutorService;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> subscribeToTopic(String str) {
        Task<Void> taskScheduleTopicOperation = scheduleTopicOperation(TopicOperation.subscribe(str));
        startTopicsSyncIfNecessary();
        return taskScheduleTopicOperation;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Task<Void> unsubscribeFromTopic(String str) {
        Task<Void> taskScheduleTopicOperation = scheduleTopicOperation(TopicOperation.unsubscribe(str));
        startTopicsSyncIfNecessary();
        return taskScheduleTopicOperation;
    }

    Task<Void> scheduleTopicOperation(TopicOperation topicOperation) {
        this.store.addTopicOperation(topicOperation);
        TaskCompletionSource<Void> taskCompletionSource = new TaskCompletionSource<>();
        addToPendingOperations(topicOperation, taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    private void addToPendingOperations(TopicOperation topicOperation, TaskCompletionSource<Void> taskCompletionSource) {
        ArrayDeque<TaskCompletionSource<Void>> arrayDeque;
        synchronized (this.pendingOperations) {
            String strSerialize = topicOperation.serialize();
            if (this.pendingOperations.containsKey(strSerialize)) {
                arrayDeque = this.pendingOperations.get(strSerialize);
            } else {
                arrayDeque = new ArrayDeque<>();
                this.pendingOperations.put(strSerialize, arrayDeque);
            }
            arrayDeque.add(taskCompletionSource);
        }
    }

    boolean hasPendingOperation() {
        return this.store.getNextTopicOperation() != null;
    }

    void startTopicsSyncIfNecessary() {
        if (hasPendingOperation()) {
            startSync();
        }
    }

    private void startSync() {
        if (isSyncScheduledOrRunning()) {
            return;
        }
        syncWithDelaySecondsInternal(0L);
    }

    void syncWithDelaySecondsInternal(long j) {
        scheduleSyncTaskWithDelaySeconds(new TopicsSyncTask(this, this.context, this.metadata, Math.min(Math.max(30L, 2 * j), MAX_DELAY_SEC)), j);
        setSyncScheduledOrRunning(true);
    }

    void scheduleSyncTaskWithDelaySeconds(Runnable runnable, long j) {
        this.syncExecutor.schedule(runnable, j, TimeUnit.SECONDS);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        if (isDebugLogEnabled() == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        android.util.Log.d(com.google.firebase.messaging.Constants.TAG, "topic sync succeeded");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean syncTopics() throws java.io.IOException {
        /*
            r2 = this;
        L0:
            monitor-enter(r2)
            com.google.firebase.messaging.TopicsStore r0 = r2.store     // Catch: java.lang.Throwable -> L2c
            com.google.firebase.messaging.TopicOperation r1 = r0.getNextTopicOperation()     // Catch: java.lang.Throwable -> L2c
            if (r1 != 0) goto L18
            boolean r0 = isDebugLogEnabled()     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L16
            java.lang.String r1 = "FirebaseMessaging"
            java.lang.String r0 = "topic sync succeeded"
            android.util.Log.d(r1, r0)     // Catch: java.lang.Throwable -> L2c
        L16:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2c
            goto L2a
        L18:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2c
            boolean r0 = r2.performTopicOperation(r1)
            if (r0 != 0) goto L21
            r0 = 0
            return r0
        L21:
            com.google.firebase.messaging.TopicsStore r0 = r2.store
            r0.removeTopicOperation(r1)
            r2.markCompletePendingOperation(r1)
            goto L0
        L2a:
            r0 = 1
            return r0
        L2c:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L2c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.TopicsSubscriber.syncTopics():boolean");
    }

    private void markCompletePendingOperation(TopicOperation topicOperation) {
        synchronized (this.pendingOperations) {
            String strSerialize = topicOperation.serialize();
            if (this.pendingOperations.containsKey(strSerialize)) {
                ArrayDeque<TaskCompletionSource<Void>> arrayDeque = this.pendingOperations.get(strSerialize);
                TaskCompletionSource<Void> taskCompletionSourcePoll = arrayDeque.poll();
                if (taskCompletionSourcePoll != null) {
                    taskCompletionSourcePoll.setResult(null);
                }
                if (arrayDeque.isEmpty()) {
                    this.pendingOperations.remove(strSerialize);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    boolean performTopicOperation(com.google.firebase.messaging.TopicOperation r10) throws java.io.IOException {
        /*
            r9 = this;
            java.lang.String r2 = "FirebaseMessaging"
            java.lang.String r6 = "Unsubscribe from topic: "
            java.lang.String r5 = "Subscribe to topic: "
            java.lang.String r1 = "Unknown topic operation"
            r8 = 0
            java.lang.String r7 = r10.getOperation()     // Catch: java.io.IOException -> La0
            int r4 = r7.hashCode()     // Catch: java.io.IOException -> La0
            r0 = 83
            r3 = 1
            if (r4 == r0) goto L17
            goto L21
        L17:
            java.lang.String r0 = "S"
            boolean r0 = r7.equals(r0)     // Catch: java.io.IOException -> La0
            if (r0 == 0) goto L25
            r0 = r8
            goto L26
        L21:
            r0 = 85
            if (r4 == r0) goto L2d
        L25:
            r0 = -1
        L26:
            java.lang.String r4 = " succeeded."
            if (r0 == 0) goto L7a
            if (r0 == r3) goto L54
            goto L37
        L2d:
            java.lang.String r0 = "U"
            boolean r0 = r7.equals(r0)     // Catch: java.io.IOException -> La0
            if (r0 == 0) goto L25
            r0 = r3
            goto L26
        L37:
            boolean r0 = isDebugLogEnabled()     // Catch: java.io.IOException -> La0
            if (r0 == 0) goto L9f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.io.IOException -> La0
            r0.<init>(r1)     // Catch: java.io.IOException -> La0
            java.lang.StringBuilder r1 = r0.append(r10)     // Catch: java.io.IOException -> La0
            java.lang.String r0 = "."
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.io.IOException -> La0
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> La0
            android.util.Log.d(r2, r0)     // Catch: java.io.IOException -> La0
            goto L9f
        L54:
            java.lang.String r0 = r10.getTopic()     // Catch: java.io.IOException -> La0
            r9.blockingUnsubscribeFromTopic(r0)     // Catch: java.io.IOException -> La0
            boolean r0 = isDebugLogEnabled()     // Catch: java.io.IOException -> La0
            if (r0 == 0) goto L9f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.io.IOException -> La0
            r1.<init>(r6)     // Catch: java.io.IOException -> La0
            java.lang.String r0 = r10.getTopic()     // Catch: java.io.IOException -> La0
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.io.IOException -> La0
            java.lang.StringBuilder r0 = r0.append(r4)     // Catch: java.io.IOException -> La0
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> La0
            android.util.Log.d(r2, r0)     // Catch: java.io.IOException -> La0
            goto L9f
        L7a:
            java.lang.String r0 = r10.getTopic()     // Catch: java.io.IOException -> La0
            r9.blockingSubscribeToTopic(r0)     // Catch: java.io.IOException -> La0
            boolean r0 = isDebugLogEnabled()     // Catch: java.io.IOException -> La0
            if (r0 == 0) goto L9f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.io.IOException -> La0
            r1.<init>(r5)     // Catch: java.io.IOException -> La0
            java.lang.String r0 = r10.getTopic()     // Catch: java.io.IOException -> La0
            java.lang.StringBuilder r0 = r1.append(r0)     // Catch: java.io.IOException -> La0
            java.lang.StringBuilder r0 = r0.append(r4)     // Catch: java.io.IOException -> La0
            java.lang.String r0 = r0.toString()     // Catch: java.io.IOException -> La0
            android.util.Log.d(r2, r0)     // Catch: java.io.IOException -> La0
        L9f:
            return r3
        La0:
            r3 = move-exception
            java.lang.String r1 = "SERVICE_NOT_AVAILABLE"
            java.lang.String r0 = r3.getMessage()
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto Lb9
            java.lang.String r1 = "INTERNAL_SERVER_ERROR"
            java.lang.String r0 = r3.getMessage()
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Ld6
        Lb9:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Topic operation failed: "
            r1.<init>(r0)
            java.lang.String r0 = r3.getMessage()
            java.lang.StringBuilder r1 = r1.append(r0)
            java.lang.String r0 = ". Will retry Topic operation."
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r2, r0)
            return r8
        Ld6:
            java.lang.String r0 = r3.getMessage()
            if (r0 != 0) goto Le2
            java.lang.String r0 = "Topic operation failed without exception message. Will retry Topic operation."
            android.util.Log.e(r2, r0)
            return r8
        Le2:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.TopicsSubscriber.performTopicOperation(com.google.firebase.messaging.TopicOperation):boolean");
    }

    private void blockingSubscribeToTopic(String str) throws IOException {
        awaitTask(this.rpc.subscribeToTopic(this.firebaseMessaging.blockingGetToken(), str));
    }

    private void blockingUnsubscribeFromTopic(String str) throws IOException {
        awaitTask(this.rpc.unsubscribeFromTopic(this.firebaseMessaging.blockingGetToken(), str));
    }

    private static <T> void awaitTask(Task<T> task) throws IOException {
        try {
            Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e = e;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e2);
        } catch (TimeoutException e3) {
            e = e3;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    synchronized boolean isSyncScheduledOrRunning() {
        return this.syncScheduledOrRunning;
    }

    synchronized void setSyncScheduledOrRunning(boolean z) {
        this.syncScheduledOrRunning = z;
    }

    static boolean isDebugLogEnabled() {
        return Log.isLoggable(Constants.TAG, 3);
    }

    TopicsStore getStore() {
        return this.store;
    }
}
