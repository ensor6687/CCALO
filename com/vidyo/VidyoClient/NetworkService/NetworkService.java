package com.vidyo.VidyoClient.NetworkService;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class NetworkService {
    private IHttpRequestASync HttpRequestASync;
    private long objPtr;

    public interface IHttpRequestASync {
        void responseCB(NetworkServiceResponseHeader networkServiceResponseHeader, long j);
    }

    public enum NetworkServiceErrorCode {
        VIDYO_NETWORKSERVICE_ERRORCODE_Ok,
        VIDYO_NETWORKSERVICE_ERRORCODE_Error,
        VIDYO_NETWORKSERVICE_ERRORCODE_MandatoryParamsMissing,
        VIDYO_NETWORKSERVICE_ERRORCODE_BadRequest,
        VIDYO_NETWORKSERVICE_ERRORCODE_MaxSimultaneousRequestsReached,
        VIDYO_NETWORKSERVICE_ERRORCODE_HttpRequestTimeOut
    }

    private native long constructCopyNative(long j);

    private native long constructNative(NetworkServiceCAInfo networkServiceCAInfo);

    private native void destructNative(long j);

    private native NetworkServiceErrorCode httpRequestASyncNative(long j, NetworkServiceRequestHeader networkServiceRequestHeader, long j2);

    public long GetObjectPtr() {
        return this.objPtr;
    }

    public class NetworkServiceRequestHeader {
        public String requestContentType = "";
        public String requestMethod = "";
        public String requestNumber = "";
        public String requestPayload = "";
        public String requestUrl = "";
        public String userAuthToken = "";
        public String userAuthUserName = "";
        public String userAuthUserPassword = "";
        public String webProxyUserName = "";
        public String webProxyUserPassword = "";

        public NetworkServiceRequestHeader() {
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof NetworkServiceRequestHeader)) {
                return false;
            }
            NetworkServiceRequestHeader networkServiceRequestHeader = (NetworkServiceRequestHeader) obj;
            return this.requestContentType.equals(networkServiceRequestHeader.requestContentType) && this.requestMethod.equals(networkServiceRequestHeader.requestMethod) && this.requestNumber.equals(networkServiceRequestHeader.requestNumber) && this.requestPayload.equals(networkServiceRequestHeader.requestPayload) && this.requestUrl.equals(networkServiceRequestHeader.requestUrl) && this.userAuthToken.equals(networkServiceRequestHeader.userAuthToken) && this.userAuthUserName.equals(networkServiceRequestHeader.userAuthUserName) && this.userAuthUserPassword.equals(networkServiceRequestHeader.userAuthUserPassword) && this.webProxyUserName.equals(networkServiceRequestHeader.webProxyUserName) && this.webProxyUserPassword.equals(networkServiceRequestHeader.webProxyUserPassword);
        }
    }

    public class NetworkServiceResponseHeader {
        public int httpResponseContentSize;
        public int httpStatusCode;
        public int webProxyIPPort;
        public NetworkServiceErrorCode errorCode = NetworkServiceErrorCode.values()[0];
        public String httpResponseContent = "";
        public String httpResponseContentType = "";
        public String requestNumber = "";
        public String webProxyIPAddress = "";

        public NetworkServiceResponseHeader() {
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof NetworkServiceResponseHeader)) {
                return false;
            }
            NetworkServiceResponseHeader networkServiceResponseHeader = (NetworkServiceResponseHeader) obj;
            return this.errorCode == networkServiceResponseHeader.errorCode && this.httpResponseContent.equals(networkServiceResponseHeader.httpResponseContent) && this.httpResponseContentSize == networkServiceResponseHeader.httpResponseContentSize && this.httpResponseContentType.equals(networkServiceResponseHeader.httpResponseContentType) && this.httpStatusCode == networkServiceResponseHeader.httpStatusCode && this.requestNumber.equals(networkServiceResponseHeader.requestNumber) && this.webProxyIPAddress.equals(networkServiceResponseHeader.webProxyIPAddress) && this.webProxyIPPort == networkServiceResponseHeader.webProxyIPPort;
        }
    }

    public NetworkService(NetworkServiceCAInfo networkServiceCAInfo) {
        this.objPtr = constructNative(networkServiceCAInfo);
    }

    public NetworkService(long j) {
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

    private void responseCB(NetworkServiceResponseHeader networkServiceResponseHeader, long j) {
        IHttpRequestASync iHttpRequestASync = this.HttpRequestASync;
        if (iHttpRequestASync != null) {
            iHttpRequestASync.responseCB(networkServiceResponseHeader, j);
        }
    }

    public NetworkServiceErrorCode httpRequestASync(NetworkServiceRequestHeader networkServiceRequestHeader, IHttpRequestASync iHttpRequestASync, long j) {
        this.HttpRequestASync = iHttpRequestASync;
        return httpRequestASyncNative(this.objPtr, networkServiceRequestHeader, j);
    }
}
