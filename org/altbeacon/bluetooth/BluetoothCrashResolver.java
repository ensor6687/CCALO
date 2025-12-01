package org.altbeacon.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.altbeacon.beacon.logging.LogManager;
import org.altbeacon.beacon.service.RangedBeacon;
import org.apache.commons.io.IOUtils;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes2.dex */
public class BluetoothCrashResolver {
    private static final int BLUEDROID_MAX_BLUETOOTH_MAC_COUNT = 1990;
    private static final int BLUEDROID_POST_DISCOVERY_ESTIMATED_BLUETOOTH_MAC_COUNT = 400;
    private static final String DISTINCT_BLUETOOTH_ADDRESSES_FILE = "BluetoothCrashResolverState.txt";
    private static final long MIN_TIME_BETWEEN_STATE_SAVES_MILLIS = 60000;
    private static final boolean PREEMPTIVE_ACTION_ENABLED = true;
    private static final long SUSPICIOUSLY_SHORT_BLUETOOTH_OFF_INTERVAL_MILLIS = 600;
    private static final String TAG = "BluetoothCrashResolver";
    private static final int TIME_TO_LET_DISCOVERY_RUN_MILLIS = 5000;
    private Context context;
    private UpdateNotifier updateNotifier;
    private boolean recoveryInProgress = false;
    private boolean discoveryStartConfirmed = false;
    private long lastBluetoothOffTime = 0;
    private long lastBluetoothTurningOnTime = 0;
    private long lastBluetoothCrashDetectionTime = 0;
    private int detectedCrashCount = 0;
    private int recoveryAttemptCount = 0;
    private boolean lastRecoverySucceeded = false;
    private long lastStateSaveTime = 0;
    private final Set<String> distinctBluetoothAddresses = new HashSet();
    private final BroadcastReceiver receiver = new BroadcastReceiver() { // from class: org.altbeacon.bluetooth.BluetoothCrashResolver.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Throwable {
            String action = intent.getAction();
            if (action.equals("android.bluetooth.adapter.action.DISCOVERY_FINISHED")) {
                if (BluetoothCrashResolver.this.recoveryInProgress) {
                    LogManager.d(BluetoothCrashResolver.TAG, "Bluetooth discovery finished", new Object[0]);
                    BluetoothCrashResolver.this.finishRecovery();
                } else {
                    LogManager.d(BluetoothCrashResolver.TAG, "Bluetooth discovery finished (external)", new Object[0]);
                }
            }
            if (action.equals("android.bluetooth.adapter.action.DISCOVERY_STARTED")) {
                if (BluetoothCrashResolver.this.recoveryInProgress) {
                    BluetoothCrashResolver.this.discoveryStartConfirmed = true;
                    LogManager.d(BluetoothCrashResolver.TAG, "Bluetooth discovery started", new Object[0]);
                } else {
                    LogManager.d(BluetoothCrashResolver.TAG, "Bluetooth discovery started (external)", new Object[0]);
                }
            }
            if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
                if (intExtra == Integer.MIN_VALUE) {
                    LogManager.d(BluetoothCrashResolver.TAG, "Bluetooth state is ERROR", new Object[0]);
                    return;
                }
                switch (intExtra) {
                    case 10:
                        LogManager.d(BluetoothCrashResolver.TAG, "Bluetooth state is OFF", new Object[0]);
                        BluetoothCrashResolver.this.lastBluetoothOffTime = SystemClock.elapsedRealtime();
                        break;
                    case 11:
                        BluetoothCrashResolver.this.lastBluetoothTurningOnTime = SystemClock.elapsedRealtime();
                        LogManager.d(BluetoothCrashResolver.TAG, "Bluetooth state is TURNING_ON", new Object[0]);
                        break;
                    case 12:
                        LogManager.d(BluetoothCrashResolver.TAG, "Bluetooth state is ON", new Object[0]);
                        LogManager.d(BluetoothCrashResolver.TAG, "Bluetooth was turned off for %s milliseconds", Long.valueOf(BluetoothCrashResolver.this.lastBluetoothTurningOnTime - BluetoothCrashResolver.this.lastBluetoothOffTime));
                        if (BluetoothCrashResolver.this.lastBluetoothTurningOnTime - BluetoothCrashResolver.this.lastBluetoothOffTime < BluetoothCrashResolver.SUSPICIOUSLY_SHORT_BLUETOOTH_OFF_INTERVAL_MILLIS) {
                            BluetoothCrashResolver.this.crashDetected();
                            break;
                        }
                        break;
                }
            }
        }
    };

    public interface UpdateNotifier {
        void dataUpdated();
    }

    private int getCrashRiskDeviceCount() {
        return 1590;
    }

    @Deprecated
    public void disableDebug() {
    }

    @Deprecated
    public void enableDebug() {
    }

    public BluetoothCrashResolver(Context context) throws Throwable {
        this.context = null;
        this.context = context.getApplicationContext();
        LogManager.d(TAG, "constructed", new Object[0]);
        loadState();
    }

    public void start() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        this.context.registerReceiver(this.receiver, intentFilter);
        LogManager.d(TAG, "started listening for BluetoothAdapter events", new Object[0]);
    }

    public void stop() throws Throwable {
        this.context.unregisterReceiver(this.receiver);
        LogManager.d(TAG, "stopped listening for BluetoothAdapter events", new Object[0]);
        saveState();
    }

    public void notifyScannedDevice(BluetoothDevice bluetoothDevice, BluetoothAdapter.LeScanCallback leScanCallback) throws Throwable {
        int size = this.distinctBluetoothAddresses.size();
        synchronized (this.distinctBluetoothAddresses) {
            this.distinctBluetoothAddresses.add(bluetoothDevice.getAddress());
        }
        int size2 = this.distinctBluetoothAddresses.size();
        if (size != size2 && size2 % 100 == 0) {
            LogManager.d(TAG, "Distinct Bluetooth devices seen: %s", Integer.valueOf(this.distinctBluetoothAddresses.size()));
        }
        if (this.distinctBluetoothAddresses.size() <= getCrashRiskDeviceCount() || this.recoveryInProgress) {
            return;
        }
        LogManager.w(TAG, "Large number of Bluetooth devices detected: %s Proactively attempting to clear out address list to prevent a crash", Integer.valueOf(this.distinctBluetoothAddresses.size()));
        LogManager.w(TAG, "Stopping LE Scan", new Object[0]);
        BluetoothAdapter.getDefaultAdapter().stopLeScan(leScanCallback);
        startRecovery();
        processStateChange();
    }

    public void crashDetected() throws Throwable {
        LogManager.w(TAG, "BluetoothService crash detected", new Object[0]);
        if (this.distinctBluetoothAddresses.size() > 0) {
            LogManager.d(TAG, "Distinct Bluetooth devices seen at crash: %s", Integer.valueOf(this.distinctBluetoothAddresses.size()));
        }
        this.lastBluetoothCrashDetectionTime = SystemClock.elapsedRealtime();
        this.detectedCrashCount++;
        if (this.recoveryInProgress) {
            LogManager.d(TAG, "Ignoring Bluetooth crash because recovery is already in progress.", new Object[0]);
        } else {
            startRecovery();
        }
        processStateChange();
    }

    public long getLastBluetoothCrashDetectionTime() {
        return this.lastBluetoothCrashDetectionTime;
    }

    public int getDetectedCrashCount() {
        return this.detectedCrashCount;
    }

    public int getRecoveryAttemptCount() {
        return this.recoveryAttemptCount;
    }

    public boolean isLastRecoverySucceeded() {
        return this.lastRecoverySucceeded;
    }

    public boolean isRecoveryInProgress() {
        return this.recoveryInProgress;
    }

    public void setUpdateNotifier(UpdateNotifier updateNotifier) {
        this.updateNotifier = updateNotifier;
    }

    public void forceFlush() throws Throwable {
        startRecovery();
        processStateChange();
    }

    private void processStateChange() throws Throwable {
        UpdateNotifier updateNotifier = this.updateNotifier;
        if (updateNotifier != null) {
            updateNotifier.dataUpdated();
        }
        if (SystemClock.elapsedRealtime() - this.lastStateSaveTime > MIN_TIME_BETWEEN_STATE_SAVES_MILLIS) {
            saveState();
        }
    }

    private void startRecovery() throws InterruptedException {
        this.recoveryAttemptCount++;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        LogManager.d(TAG, "about to check if discovery is active", new Object[0]);
        if (!defaultAdapter.isDiscovering()) {
            LogManager.w(TAG, "Recovery attempt started", new Object[0]);
            this.recoveryInProgress = true;
            this.discoveryStartConfirmed = false;
            LogManager.d(TAG, "about to command discovery", new Object[0]);
            if (!defaultAdapter.startDiscovery()) {
                LogManager.w(TAG, "Can't start discovery.  Is Bluetooth turned on?", new Object[0]);
            }
            LogManager.d(TAG, "startDiscovery commanded.  isDiscovering()=%s", Boolean.valueOf(defaultAdapter.isDiscovering()));
            LogManager.d(TAG, "We will be cancelling this discovery in %s milliseconds.", Integer.valueOf(TIME_TO_LET_DISCOVERY_RUN_MILLIS));
            cancelDiscovery();
            return;
        }
        LogManager.w(TAG, "Already discovering.  Recovery attempt abandoned.", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void finishRecovery() {
        LogManager.w(TAG, "Recovery attempt finished", new Object[0]);
        synchronized (this.distinctBluetoothAddresses) {
            this.distinctBluetoothAddresses.clear();
        }
        this.recoveryInProgress = false;
    }

    private void saveState() throws Throwable {
        OutputStreamWriter outputStreamWriter;
        this.lastStateSaveTime = SystemClock.elapsedRealtime();
        OutputStreamWriter outputStreamWriter2 = null;
        try {
            try {
                try {
                    outputStreamWriter = new OutputStreamWriter(this.context.openFileOutput(DISTINCT_BLUETOOTH_ADDRESSES_FILE, 0));
                    try {
                        outputStreamWriter.write(this.lastBluetoothCrashDetectionTime + IOUtils.LINE_SEPARATOR_UNIX);
                        outputStreamWriter.write(this.detectedCrashCount + IOUtils.LINE_SEPARATOR_UNIX);
                        outputStreamWriter.write(this.recoveryAttemptCount + IOUtils.LINE_SEPARATOR_UNIX);
                        outputStreamWriter.write(this.lastRecoverySucceeded ? "1\n" : "0\n");
                        synchronized (this.distinctBluetoothAddresses) {
                            Iterator<String> it2 = this.distinctBluetoothAddresses.iterator();
                            while (it2.hasNext()) {
                                outputStreamWriter.write(it2.next());
                                outputStreamWriter.write(IOUtils.LINE_SEPARATOR_UNIX);
                            }
                        }
                        outputStreamWriter.close();
                    } catch (IOException unused) {
                        outputStreamWriter2 = outputStreamWriter;
                        LogManager.w(TAG, "Can't write macs to %s", DISTINCT_BLUETOOTH_ADDRESSES_FILE);
                        if (outputStreamWriter2 != null) {
                            outputStreamWriter2.close();
                        }
                        LogManager.d(TAG, "Wrote %s Bluetooth addresses", Integer.valueOf(this.distinctBluetoothAddresses.size()));
                    } catch (Throwable th) {
                        th = th;
                        if (outputStreamWriter != null) {
                            try {
                                outputStreamWriter.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    outputStreamWriter = outputStreamWriter2;
                }
            } catch (IOException unused3) {
            }
        } catch (IOException unused4) {
        }
        LogManager.d(TAG, "Wrote %s Bluetooth addresses", Integer.valueOf(this.distinctBluetoothAddresses.size()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        if (r5 == null) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void loadState() throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r2 = "BluetoothCrashResolver"
            java.lang.String r3 = "BluetoothCrashResolverState.txt"
            r5 = 0
            android.content.Context r0 = r6.context     // Catch: java.lang.NumberFormatException -> L61 java.io.IOException -> L6d java.lang.Throwable -> L8f
            java.io.FileInputStream r1 = r0.openFileInput(r3)     // Catch: java.lang.NumberFormatException -> L61 java.io.IOException -> L6d java.lang.Throwable -> L8f
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.NumberFormatException -> L61 java.io.IOException -> L6d java.lang.Throwable -> L8f
            java.io.InputStreamReader r0 = new java.io.InputStreamReader     // Catch: java.lang.NumberFormatException -> L61 java.io.IOException -> L6d java.lang.Throwable -> L8f
            r0.<init>(r1)     // Catch: java.lang.NumberFormatException -> L61 java.io.IOException -> L6d java.lang.Throwable -> L8f
            r4.<init>(r0)     // Catch: java.lang.NumberFormatException -> L61 java.io.IOException -> L6d java.lang.Throwable -> L8f
            java.lang.String r0 = r4.readLine()     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
            if (r0 == 0) goto L21
            long r0 = java.lang.Long.parseLong(r0)     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
            r6.lastBluetoothCrashDetectionTime = r0     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
        L21:
            java.lang.String r0 = r4.readLine()     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
            if (r0 == 0) goto L2d
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
            r6.detectedCrashCount = r0     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
        L2d:
            java.lang.String r0 = r4.readLine()     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
            if (r0 == 0) goto L39
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
            r6.recoveryAttemptCount = r0     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
        L39:
            java.lang.String r1 = r4.readLine()     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
            if (r1 == 0) goto L4d
            r0 = 0
            r6.lastRecoverySucceeded = r0     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
            java.lang.String r0 = "1"
            boolean r0 = r1.equals(r0)     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
            if (r0 == 0) goto L4d
            r0 = 1
            r6.lastRecoverySucceeded = r0     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
        L4d:
            java.lang.String r1 = r4.readLine()     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
            if (r1 == 0) goto L59
            java.util.Set<java.lang.String> r0 = r6.distinctBluetoothAddresses     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
            r0.add(r1)     // Catch: java.lang.NumberFormatException -> L5d java.io.IOException -> L5f java.lang.Throwable -> L91
            goto L4d
        L59:
            r4.close()     // Catch: java.io.IOException -> L7b
            goto L7b
        L5d:
            r5 = r4
            goto L61
        L5f:
            r5 = r4
            goto L6d
        L61:
            java.lang.String r1 = "Can't parse file %s"
            java.lang.Object[] r0 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L8f
            org.altbeacon.beacon.logging.LogManager.w(r2, r1, r0)     // Catch: java.lang.Throwable -> L8f
            if (r5 == 0) goto L7b
            goto L78
        L6d:
            java.lang.String r1 = "Can't read macs from %s"
            java.lang.Object[] r0 = new java.lang.Object[]{r3}     // Catch: java.lang.Throwable -> L8f
            org.altbeacon.beacon.logging.LogManager.w(r2, r1, r0)     // Catch: java.lang.Throwable -> L8f
            if (r5 == 0) goto L7b
        L78:
            r5.close()     // Catch: java.io.IOException -> L7b
        L7b:
            java.util.Set<java.lang.String> r0 = r6.distinctBluetoothAddresses
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r1 = new java.lang.Object[]{r0}
            java.lang.String r0 = "Read %s Bluetooth addresses"
            org.altbeacon.beacon.logging.LogManager.d(r2, r0, r1)
            return
        L8f:
            r0 = move-exception
            goto L93
        L91:
            r0 = move-exception
            r5 = r4
        L93:
            if (r5 == 0) goto L98
            r5.close()     // Catch: java.io.IOException -> L98
        L98:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.altbeacon.bluetooth.BluetoothCrashResolver.loadState():void");
    }

    private void cancelDiscovery() throws InterruptedException {
        try {
            Thread.sleep(RangedBeacon.DEFAULT_MAX_TRACKING_AGE);
            if (!this.discoveryStartConfirmed) {
                LogManager.w(TAG, "BluetoothAdapter.ACTION_DISCOVERY_STARTED never received.  Recovery may fail.", new Object[0]);
            }
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter.isDiscovering()) {
                LogManager.d(TAG, "Cancelling discovery", new Object[0]);
                defaultAdapter.cancelDiscovery();
            } else {
                LogManager.d(TAG, "Discovery not running.  Won't cancel it", new Object[0]);
            }
        } catch (InterruptedException unused) {
            LogManager.d(TAG, "DiscoveryCanceller sleep interrupted.", new Object[0]);
        }
    }
}
