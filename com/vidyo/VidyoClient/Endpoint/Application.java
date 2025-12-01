package com.vidyo.VidyoClient.Endpoint;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class Application {
    private IRegisterUpdaterEventListener RegisterUpdaterEventListener;
    private long objPtr;

    public enum ApplicationDownloadFailedReason {
        VIDYO_APPLICATION_DOWNLOADFAILEDREASON_WebProxyAuthenticationRequired,
        VIDYO_APPLICATION_DOWNLOADFAILEDREASON_MiscError
    }

    public interface IRegisterUpdaterEventListener {
        void downloadCompletedCallback(String str, String str2);

        void downloadFailedCallback(ApplicationDownloadFailedReason applicationDownloadFailedReason);
    }

    private native long constructCopyNative(long j);

    private native long constructNative(Endpoint endpoint);

    private native void destructNative(long j);

    private native boolean registerUpdaterEventListenerNative(long j);

    private native void setWebProxyCredentialsNative(long j, String str, String str2);

    private native boolean startUpdateServiceNative(long j, String str, String str2, String str3, String str4, String str5, String str6);

    private native void stopUpdateServiceNative(long j);

    public long GetObjectPtr() {
        return this.objPtr;
    }

    public Application(Endpoint endpoint) {
        this.objPtr = constructNative(endpoint);
    }

    public Application(long j) {
        this.objPtr = constructCopyNative(j);
    }

    protected void dispose() {
        long j = this.objPtr;
        if (j != 0) {
            destructNative(j);
        }
        this.objPtr = 0L;
    }

    protected void finalize() throws Throwable {
        try {
            dispose();
        } finally {
            super.finalize();
        }
    }

    private void downloadCompletedCallback(String str, String str2) {
        IRegisterUpdaterEventListener iRegisterUpdaterEventListener = this.RegisterUpdaterEventListener;
        if (iRegisterUpdaterEventListener != null) {
            iRegisterUpdaterEventListener.downloadCompletedCallback(str, str2);
        }
    }

    private void downloadFailedCallback(ApplicationDownloadFailedReason applicationDownloadFailedReason) {
        IRegisterUpdaterEventListener iRegisterUpdaterEventListener = this.RegisterUpdaterEventListener;
        if (iRegisterUpdaterEventListener != null) {
            iRegisterUpdaterEventListener.downloadFailedCallback(applicationDownloadFailedReason);
        }
    }

    public boolean registerUpdaterEventListener(IRegisterUpdaterEventListener iRegisterUpdaterEventListener) {
        this.RegisterUpdaterEventListener = iRegisterUpdaterEventListener;
        return registerUpdaterEventListenerNative(this.objPtr);
    }

    public void setWebProxyCredentials(String str, String str2) {
        setWebProxyCredentialsNative(this.objPtr, str, str2);
    }

    public boolean startUpdateService(String str, String str2, String str3, String str4, String str5, String str6) {
        return startUpdateServiceNative(this.objPtr, str, str2, str3, str4, str5, str6);
    }

    public void stopUpdateService() {
        stopUpdateServiceNative(this.objPtr);
    }
}
