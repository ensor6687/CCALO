package com.twca.mid;

import android.app.KeyguardManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public String f60a;
    public final String b;
    public final String c;
    public final ArrayList d;
    public String e;
    public String f;
    public String g;
    public String h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public final boolean o;
    public final List<String> p;

    public b() {
        this.o = true;
        this.p = Arrays.asList("46693", "46697", "46699");
        this.b = Build.BRAND + ',' + Build.DEVICE;
        this.c = Build.VERSION.RELEASE;
        this.i = false;
        this.j = false;
        this.d = new ArrayList();
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = false;
        this.f = "";
        this.g = "";
    }

    public b(boolean z) {
        this();
        this.o = z;
    }

    public static String a() {
        try {
            Iterator it2 = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it2.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it2.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        String hostAddress = inetAddress.getHostAddress();
                        if (hostAddress.indexOf(58) < 0) {
                            return hostAddress;
                        }
                    }
                }
            }
            return "";
        } catch (SocketException e) {
            com.twca.mid.core.b.b("b", "fetchDeviceIp error" + e.toString());
            return "";
        }
    }

    public final com.twca.mid.core.c a(Context context) throws Exception {
        com.twca.mid.core.c cVar;
        try {
            this.f60a = context.getPackageName();
            if (this.o && com.twca.android.util.a.a(context)) {
                this.n = true;
            }
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                throw new Exception("cannot get NetworkInfo.");
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                this.k = activeNetworkInfo.isRoaming();
                int type = activeNetworkInfo.getType();
                if (type == 0) {
                    this.m = true;
                } else if (type != 1) {
                    this.m = false;
                } else {
                    this.l = true;
                }
            } else {
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
                if (networkInfo != null) {
                    this.k = networkInfo.isRoaming();
                    if (!networkInfo.isConnected()) {
                        this.m = false;
                    }
                }
            }
            if (this.m) {
                c(context);
                if (b(context) != com.twca.mid.core.c.SUCCESS) {
                    return b(context);
                }
            }
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (keyguardManager != null) {
                this.i = keyguardManager.isDeviceSecure();
            } else {
                this.i = false;
            }
            if (this.n) {
                cVar = com.twca.mid.core.c.ENV_ROOTED_DEVICE_ERR;
            } else if (this.l) {
                cVar = com.twca.mid.core.c.ENV_CONNECT_WIFI_ERR;
            } else {
                if (this.m) {
                    return com.twca.mid.core.c.SUCCESS;
                }
                cVar = com.twca.mid.core.c.ENV_CONNECT_MOBILE_NETWORK_ERR;
            }
            return com.twca.mid.core.c.a(cVar);
        } catch (Exception e) {
            com.twca.mid.core.b.b("b", "fetch Exception: " + e.toString());
            return com.twca.mid.core.c.a(com.twca.mid.core.c.ENV_GET_DEVICE_INFO_ERR);
        }
    }

    public final com.twca.mid.core.c b(Context context) {
        String strSubstring = "";
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                com.twca.mid.core.b.b("b", "TelephonyManager is null");
                return com.twca.mid.core.c.a(com.twca.mid.core.c.ENV_UNSUPPORTED_SIM_ERR);
            }
            String string = Build.VERSION.SDK_INT >= 29 ? Settings.Secure.getString(context.getContentResolver(), "android_id") : Build.getSerial();
            this.e = string;
            if (TextUtils.isEmpty(string)) {
                this.e = "unKnown";
            }
            this.h = a();
            String simOperator = telephonyManager.getSimOperator();
            if (TextUtils.isEmpty(simOperator) && this.p.contains(simOperator) && this.j) {
                this.f = "";
            } else {
                this.f = simOperator.substring(0, 3);
                strSubstring = simOperator.substring(3);
            }
            this.g = strSubstring;
            return com.twca.mid.core.c.SUCCESS;
        } catch (Exception e) {
            com.twca.mid.core.b.b("b", "fetchCurrentSim: " + e);
            return com.twca.mid.core.c.a(com.twca.mid.core.c.ENV_UNSUPPORTED_SIM_ERR);
        }
    }

    public final void c(Context context) {
        List<SubscriptionInfo> activeSubscriptionInfoList;
        SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService("telephony_subscription_service");
        if (subscriptionManager == null || (activeSubscriptionInfoList = subscriptionManager.getActiveSubscriptionInfoList()) == null) {
            return;
        }
        this.j = activeSubscriptionInfoList.size() > 1;
        for (SubscriptionInfo subscriptionInfo : activeSubscriptionInfoList) {
            this.d.add(String.format("%03d%02d", Integer.valueOf(subscriptionInfo.getMcc()), Integer.valueOf(subscriptionInfo.getMnc())));
        }
        if (this.j && this.p.contains(this.d.get(0))) {
            Collections.sort(this.d, Collections.reverseOrder());
        }
    }
}
