package com.ibm.tw.gbs.ixtein.plugin;

import android.util.Log;
import com.nimbusds.jose.HeaderParameterNames;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.LOG;
import org.apache.cordova.PluginResult;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.ibm.tw.gbs.ixtein.plugin.a, reason: case insensitive filesystem */
/* loaded from: C:\Users\Administrator\AppData\Local\Temp\apk-editor-studio\apk\{d78a09b9-539d-4a9f-af93-9b53880eb23b}\classes3.dex */
public final class C0094a extends AbstractC0096c {
    public static final String g = "Logger:".concat(C0094a.class.getName());
    public final HashMap f = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(java.lang.String r9, org.json.JSONObject r10, java.lang.String r11, org.apache.cordova.CallbackContext r12) {
        /*
            com.ibm.tw.gbs.ixtein.plugin.l r8 = new com.ibm.tw.gbs.ixtein.plugin.l
            r8.<init>(r9, r10, r11)
            com.ibm.tw.gbs.ixtein.plugin.o r0 = com.ibm.tw.gbs.ixtein.plugin.o.e
            if (r0 != 0) goto L10
            com.ibm.tw.gbs.ixtein.plugin.o r0 = new com.ibm.tw.gbs.ixtein.plugin.o
            r0.<init>()
            com.ibm.tw.gbs.ixtein.plugin.o.e = r0
        L10:
            com.ibm.tw.gbs.ixtein.plugin.o r9 = com.ibm.tw.gbs.ixtein.plugin.o.e
            monitor-enter(r9)
            java.util.ArrayList r0 = r9.a()     // Catch: java.lang.Throwable -> L59
            java.util.ArrayList r7 = r9.d     // Catch: java.lang.Throwable -> L59
            java.util.Iterator r6 = r0.iterator()     // Catch: java.lang.Throwable -> L59
            r5 = 0
            r4 = r5
        L1f:
            boolean r0 = r6.hasNext()     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L4f
            java.lang.Object r3 = r6.next()     // Catch: java.lang.Throwable -> L59
            com.ibm.tw.gbs.ixtein.plugin.m r3 = (com.ibm.tw.gbs.ixtein.plugin.m) r3     // Catch: java.lang.Throwable -> L59
            r2 = 1
            if (r3 == 0) goto L39
            com.ibm.tw.gbs.ixtein.IXActionReceiver r0 = r3.f25a     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L39
            java.lang.String r1 = r3.b     // Catch: java.lang.Throwable -> L59
            java.lang.String r0 = r8.c     // Catch: java.lang.Throwable -> L59
            if (r1 != 0) goto L41
            goto L3b
        L39:
            r0 = r5
            goto L3e
        L3b:
            if (r0 != 0) goto L41
            r0 = r2
        L3e:
            if (r0 == 0) goto L1f
            goto L48
        L41:
            if (r1 == 0) goto L39
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L59
            goto L3e
        L48:
            com.ibm.tw.gbs.ixtein.IXActionReceiver r0 = r3.f25a     // Catch: java.lang.Throwable -> L59
            com.ibm.tw.gbs.ixtein.plugin.o.b(r0, r8)     // Catch: java.lang.Throwable -> L59
            r4 = r2
            goto L1f
        L4f:
            if (r4 != 0) goto L54
            r7.add(r8)     // Catch: java.lang.Throwable -> L59
        L54:
            monitor-exit(r9)
            r12.success()
            return
        L59:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ibm.tw.gbs.ixtein.plugin.C0094a.a(java.lang.String, org.json.JSONObject, java.lang.String, org.apache.cordova.CallbackContext):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(org.json.JSONArray r10, org.apache.cordova.CallbackContext r11) throws org.json.JSONException {
        /*
            r9 = this;
            r6 = 1
            org.json.JSONObject r1 = r10.getJSONObject(r6)
            java.lang.String r0 = "id"
            boolean r0 = r1.isNull(r0)
            r2 = 0
            if (r0 == 0) goto L53
            r5 = r2
        Lf:
            java.lang.String r0 = "tag"
            boolean r0 = r1.isNull(r0)
            if (r0 == 0) goto L4c
        L17:
            r9.a(r5)
            java.lang.String r3 = com.ibm.tw.gbs.ixtein.plugin.C0094a.g
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Adding receiver :: "
            r1.<init>(r0)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r0 = ", tag :: "
            java.lang.StringBuilder r0 = r1.append(r0)
            java.lang.StringBuilder r0 = r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r3, r0)
            com.ibm.tw.gbs.ixtein.plugin.n r4 = new com.ibm.tw.gbs.ixtein.plugin.n
            r4.<init>(r11)
            com.ibm.tw.gbs.ixtein.plugin.o r0 = com.ibm.tw.gbs.ixtein.plugin.o.e
            if (r0 != 0) goto L48
            com.ibm.tw.gbs.ixtein.plugin.o r0 = new com.ibm.tw.gbs.ixtein.plugin.o
            r0.<init>()
            com.ibm.tw.gbs.ixtein.plugin.o.e = r0
        L48:
            com.ibm.tw.gbs.ixtein.plugin.o r7 = com.ibm.tw.gbs.ixtein.plugin.o.e
            monitor-enter(r7)
            goto L5a
        L4c:
            java.lang.String r0 = "tag"
            java.lang.String r2 = r1.getString(r0)
            goto L17
        L53:
            java.lang.String r0 = "id"
            java.lang.String r5 = r1.getString(r0)
            goto Lf
        L5a:
            com.ibm.tw.gbs.ixtein.plugin.m r8 = new com.ibm.tw.gbs.ixtein.plugin.m     // Catch: java.lang.Throwable -> La1
            r8.<init>(r4, r2)     // Catch: java.lang.Throwable -> La1
            java.util.ArrayList r0 = r7.f27a     // Catch: java.lang.Throwable -> La1
            r0.add(r8)     // Catch: java.lang.Throwable -> La1
            java.util.ArrayList r0 = r7.c     // Catch: java.lang.Throwable -> La1
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> La1
        L6a:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> La1
            if (r0 == 0) goto L9a
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> La1
            com.ibm.tw.gbs.ixtein.plugin.l r2 = (com.ibm.tw.gbs.ixtein.plugin.l) r2     // Catch: java.lang.Throwable -> La1
            com.ibm.tw.gbs.ixtein.IXActionReceiver r0 = r8.f25a     // Catch: java.lang.Throwable -> La1
            if (r0 == 0) goto L7c
            if (r2 != 0) goto L80
        L7c:
            r0 = 0
        L7d:
            if (r0 == 0) goto L6a
            goto L91
        L80:
            java.lang.String r1 = r8.b     // Catch: java.lang.Throwable -> La1
            java.lang.String r0 = r2.c     // Catch: java.lang.Throwable -> La1
            if (r1 != 0) goto L8a
            if (r0 != 0) goto L8a
            r0 = r6
            goto L7d
        L8a:
            if (r1 == 0) goto L7c
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> La1
            goto L7d
        L91:
            r3.remove()     // Catch: java.lang.Throwable -> La1
            com.ibm.tw.gbs.ixtein.IXActionReceiver r0 = r8.f25a     // Catch: java.lang.Throwable -> La1
            com.ibm.tw.gbs.ixtein.plugin.o.b(r0, r2)     // Catch: java.lang.Throwable -> La1
            goto L6a
        L9a:
            monitor-exit(r7)
            java.util.HashMap r0 = r9.f
            r0.put(r5, r4)
            return
        La1:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ibm.tw.gbs.ixtein.plugin.C0094a.b(org.json.JSONArray, org.apache.cordova.CallbackContext):void");
    }

    public final /* synthetic */ void c(JSONArray jSONArray, CallbackContext callbackContext) throws JSONException {
        try {
            JSONObject jSONObject = jSONArray.getJSONObject(1);
            a(jSONObject.isNull("action") ? null : jSONObject.getString("action"), jSONObject.isNull("data") ? null : jSONObject.getJSONObject("data"), jSONObject.isNull(HeaderParameterNames.AUTHENTICATION_TAG) ? null : jSONObject.getString(HeaderParameterNames.AUTHENTICATION_TAG), callbackContext);
        } catch (JSONException e) {
            Log.e(g, e.getMessage());
            callbackContext.error("sendActionToNative - Error parsing data");
        }
    }

    @Override // com.ibm.tw.gbs.ixtein.plugin.AbstractC0096c
    public final void a(final JSONArray jSONArray, final CallbackContext callbackContext) {
        try {
            String string = jSONArray.get(0).toString();
            Log.d(g, "##$## execute main task method = " + string);
            if ("addActionReceiver".equals(string)) {
                b(jSONArray, callbackContext);
            } else if ("removeActionReceiver".equals(string)) {
                a(jSONArray.getString(0));
                callbackContext.success();
            } else if ("sendActionToNative".equals(string)) {
                this.f21a.getThreadPool().execute(new Runnable() { // from class: com.ibm.tw.gbs.ixtein.plugin.a$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        this.f$0.c(jSONArray, callbackContext);
                    }
                });
            }
        } catch (Exception e) {
            Log.e(g, e.getMessage());
            callbackContext.sendPluginResult(new PluginResult(PluginResult.Status.OK, e.getMessage()));
        }
    }

    public final void a(String str) {
        if (!this.f.containsKey(str)) {
            Log.d(g, "Receiver :: " + str + " not found. Nothing to remove.");
            return;
        }
        Log.d(g, "Receiver :: " + str + " found. Removing.");
        n nVar = (n) this.f.get(str);
        if (nVar != null) {
            if (o.e == null) {
                o.e = new o();
            }
            o oVar = o.e;
            synchronized (oVar) {
                Iterator it2 = oVar.f27a.iterator();
                while (it2.hasNext()) {
                    if (((m) it2.next()).f25a == nVar) {
                        it2.remove();
                    }
                }
            }
            LOG.d(n.b, "releaseCallbackContext");
            nVar.f26a.error(0);
            this.f.remove(str);
        }
    }
}
