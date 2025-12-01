package qe;

import com.ws.WebSocketClient.ThreadType;
import com.ws.WebSocketClient.WebSocketException;
import com.ws.WebSocketClient.WebSocketState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: qe.vx, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public class C0458vx {
    public List<Yx> UU;
    public final C0425qx gU;
    public final List<Yx> kU = new ArrayList();
    public boolean bU = true;

    public C0458vx(C0425qx c0425qx) {
        this.gU = c0425qx;
    }

    public static Object Huz(int i, Object... objArr) {
        List arrayList;
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 12:
                C0458vx c0458vx = (C0458vx) objArr[0];
                synchronized (c0458vx.kU) {
                    if (c0458vx.bU) {
                        arrayList = new ArrayList(c0458vx.kU.size());
                        Iterator<Yx> it2 = c0458vx.kU.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(it2.next());
                        }
                        c0458vx.UU = arrayList;
                        c0458vx.bU = false;
                    } else {
                        arrayList = c0458vx.UU;
                    }
                }
                return arrayList;
            default:
                return null;
        }
    }

    private Object Quz(int i, Object... objArr) {
        switch (i % ((-430309761) ^ Xe.UU())) {
            case 1:
                Yx yx = (Yx) objArr[0];
                if (yx != null) {
                    synchronized (this.kU) {
                        this.kU.add(yx);
                        this.bU = true;
                    }
                }
                return null;
            case 2:
                List<Yx> list = (List) objArr[0];
                if (list != null) {
                    synchronized (this.kU) {
                        for (Yx yx2 : list) {
                            if (yx2 != null) {
                                this.kU.add(yx2);
                                this.bU = true;
                            }
                        }
                    }
                }
                return null;
            case 3:
                WebSocketException webSocketException = (WebSocketException) objArr[0];
                for (Yx yx3 : UU(this)) {
                    try {
                        yx3.onError(this.gU, webSocketException);
                    } catch (Throwable th) {
                        try {
                            yx3.handleCallbackError(this.gU, th);
                        } catch (Throwable unused) {
                        }
                    }
                }
                return null;
            case 4:
                WebSocketException webSocketException2 = (WebSocketException) objArr[0];
                C0354jx c0354jx = (C0354jx) objArr[1];
                for (Yx yx4 : UU(this)) {
                    try {
                        yx4.onSendError(this.gU, webSocketException2, c0354jx);
                    } catch (Throwable th2) {
                        try {
                            yx4.handleCallbackError(this.gU, th2);
                        } catch (Throwable unused2) {
                        }
                    }
                }
                return null;
            case 5:
                WebSocketState webSocketState = (WebSocketState) objArr[0];
                for (Yx yx5 : UU(this)) {
                    try {
                        yx5.onStateChanged(this.gU, webSocketState);
                    } catch (Throwable th3) {
                        try {
                            yx5.handleCallbackError(this.gU, th3);
                        } catch (Throwable unused3) {
                        }
                    }
                }
                return null;
            case 6:
                ThreadType threadType = (ThreadType) objArr[0];
                Thread thread = (Thread) objArr[1];
                for (Yx yx6 : UU(this)) {
                    try {
                        yx6.onThreadCreated(this.gU, threadType, thread);
                    } catch (Throwable th4) {
                        try {
                            yx6.handleCallbackError(this.gU, th4);
                        } catch (Throwable unused4) {
                        }
                    }
                }
                return null;
            case 7:
                WebSocketException webSocketException3 = (WebSocketException) objArr[0];
                for (Yx yx7 : UU(this)) {
                    try {
                        yx7.onUnexpectedError(this.gU, webSocketException3);
                    } catch (Throwable th5) {
                        try {
                            yx7.handleCallbackError(this.gU, th5);
                        } catch (Throwable unused5) {
                        }
                    }
                }
                return null;
            case 8:
                synchronized (this.kU) {
                    if (this.kU.size() != 0) {
                        this.kU.clear();
                        this.bU = true;
                    }
                }
                return null;
            case 9:
                Yx yx8 = (Yx) objArr[0];
                if (yx8 != null) {
                    synchronized (this.kU) {
                        if (this.kU.remove(yx8)) {
                            this.bU = true;
                        }
                    }
                }
                return null;
            case 10:
                List<Yx> list2 = (List) objArr[0];
                if (list2 != null) {
                    synchronized (this.kU) {
                        for (Yx yx9 : list2) {
                            if (yx9 != null && this.kU.remove(yx9)) {
                                this.bU = true;
                            }
                        }
                    }
                }
                return null;
            default:
                return null;
        }
    }

    public static List UU(C0458vx c0458vx) {
        return (List) Huz(211162, c0458vx);
    }

    public void JfU(List<Yx> list) {
        Quz(267810, list);
    }

    public Object mnz(int i, Object... objArr) {
        return Quz(i, objArr);
    }

    public void nfU(List<Yx> list) {
        Quz(324452, list);
    }
}
